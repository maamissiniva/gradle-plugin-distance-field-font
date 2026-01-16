package maamissiniva.gradle.plugin.distancefieldfont;

import org.gradle.api.file.ConfigurableFileCollection;
import org.gradle.api.provider.Property;

// Could expose more properties that would control the font generation process.
public abstract class DistanceFieldFontPluginExtension {
    
    // font files to process
    abstract public Property<ConfigurableFileCollection> getFiles();
    
    // Output directory, should default to asset construction directory.
    
}
