package maamissiniva.gradle.plugin.distancefieldfont;

import java.io.File;

import org.gradle.api.DefaultTask;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.file.Directory;
import org.gradle.api.provider.Provider;
import org.gradle.api.tasks.Copy;
import org.gradle.api.tasks.TaskProvider;
import org.gradle.api.tasks.bundling.Zip;
import org.gradle.language.base.plugins.LifecycleBasePlugin;

import maamissiniva.distancefieldfont.DistanceFieldFont;

public class DistanceFieldFontPlugin implements Plugin<Project> {
    
    @Override
    public void apply(Project project) {
        project.getPluginManager().apply(LifecycleBasePlugin.class);

        DistanceFieldFontPluginExtension extension = project
            .getExtensions()
            .create("distanceFieldFonts", DistanceFieldFontPluginExtension.class);
        extension.getFiles().convention(project.files(project.relativeProjectPath("src/main/ttf")));
        
        Provider<Directory> dffDir = project.getLayout().getBuildDirectory().dir("dff");
        
        TaskProvider<DefaultTask> dffTask = project.getTasks().register("buildDFF", DefaultTask.class, task -> {
            task.getInputs().files(extension.getFiles());
            task.getOutputs().dir(dffDir);
            task.getActions().add(x -> {
                for (File ttfDir : extension.getFiles().get()) {
                    for (File ttf : project.fileTree(ttfDir)) {
                        String relative = ttf.getParent().substring(ttfDir.getPath().length());
                        while (relative.startsWith("/"))
                            relative = relative.substring(1);
                        System.out.println("dir " + ttfDir + " / file " + ttf + " relative '" + relative + "'");
                        File dffOutputDir = dffDir.get().getAsFile();
                        if (! relative.isEmpty())
                            dffOutputDir = new File(dffOutputDir, relative);
                        if (! dffOutputDir.exists())
                            dffOutputDir.mkdirs();
                        System.out.println("dff file generation dir : '" + dffOutputDir + "'");
                        try {
                            DistanceFieldFont.generateDistanceField(ttf, dffOutputDir);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            });
        });
        
        project.getPluginManager().withPlugin("io.github.maamissiniva.assets-library", p -> { 
            project.getTasks().findByName("buildAssetsZip").dependsOn(dffTask.getName());
            ((Zip)project.getTasks().findByName("buildAssetsZip")).from(dffDir);
        });

        project.getPluginManager().withPlugin("java", p -> { 
            Copy pr = (Copy)project.getTasks().getByName("processResources");
            pr.from(dffDir);
            pr.dependsOn(dffTask);
        });
        
        project.getTasks().findByName(LifecycleBasePlugin.BUILD_TASK_NAME).dependsOn(dffTask.getName());
    }

}
