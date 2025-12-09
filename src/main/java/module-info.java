module dev.ikm.komet.plugins.custom {
    // Required modules
    requires dev.ikm.komet.layout;

    requires javafx.controls;
    requires javafx.graphics;
    requires dev.ikm.komet.preferences;

    // Export your plugin packages
    exports dev.ikm.komet.plugins.custom.supplemental;

    // Register the Factory as a service provider for PluginServiceLoader discovery
    provides dev.ikm.komet.layout.KlArea.Factory
            with dev.ikm.komet.plugins.custom.supplemental.CustomSupplementalArea.Factory;

    provides dev.ikm.komet.layout.area.KlSupplementalArea.Factory
            with dev.ikm.komet.plugins.custom.supplemental.CustomSupplementalArea.Factory;
}