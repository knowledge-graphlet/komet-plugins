
package dev.ikm.komet.plugins.custom.supplemental;

import dev.ikm.komet.layout.KlArea;
import dev.ikm.komet.layout.KlParent;
import dev.ikm.komet.layout.area.AreaGridSettings;
import dev.ikm.komet.layout.area.KlSupplementalArea;
import dev.ikm.komet.layout.preferences.KlPreferencesFactory;
import dev.ikm.komet.layout_engine.blueprint.SupplementalAreaBlueprint;
import dev.ikm.komet.preferences.KometPreferences;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

/**
 * Custom supplemental area implementation that provides additional UI content.
 * Extends SupplementalAreaBlueprint and implements KlSupplementalArea and KlParent.
 */
public final class CustomSupplementalArea
        extends SupplementalAreaBlueprint
        implements KlSupplementalArea<BorderPane>, KlParent<BorderPane> {

    {
        fxObject().setPadding(new Insets(15));
    }

    public CustomSupplementalArea(KometPreferences preferences) {
        super(preferences);
        initializeUI();
    }

    public CustomSupplementalArea(KlPreferencesFactory preferencesFactory, KlArea.Factory areaFactory) {
        super(preferencesFactory, areaFactory);
        initializeUI();
    }


    private void initializeUI() {

        VBox contentContainer = new VBox(10);
        contentContainer.setAlignment(Pos.CENTER);
        Label titleLabel = new Label("Custom Supplemental Area");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Label descriptionLabel = new Label("This is a plugin-based supplemental area.\nAdd your custom content here.");
        descriptionLabel.setStyle("-fx-text-fill: #666666;");
        descriptionLabel.setWrapText(true);
        contentContainer.getChildren().addAll(titleLabel, descriptionLabel);
        fxObject().setBottom(contentContainer);
    }

    @Override
    protected void subAreaRestoreFromPreferencesOrDefault() {
        // Restore any persisted state from preferences, or initialize with defaults.
        // For this example, we just initialize with defaults (already done in constructor).
    }

    @Override
    protected void subAreaRevert() {

    }

    @Override
    protected void subAreaSave() {

    }

    @Override
    public void knowledgeLayoutUnbind() {

    }

    @Override
    public void knowledgeLayoutBind() {

    }

    /**
     * Factory for creating CustomSupplementalArea instances.
     * Registered as a service provider for PluginServiceLoader discovery.
     */
    public static class Factory implements KlSupplementalArea.Factory<BorderPane, CustomSupplementalArea> {
        @Override
        public CustomSupplementalArea create(KlPreferencesFactory preferencesFactory) {
            return new CustomSupplementalArea(preferencesFactory, this);
        }

        @Override
        public CustomSupplementalArea restore(KometPreferences preferences) {
            return new CustomSupplementalArea(preferences);
        }

        @Override
        public CustomSupplementalArea create(KlPreferencesFactory preferencesFactory, AreaGridSettings areaGridSettings) {
            CustomSupplementalArea area = new CustomSupplementalArea(preferencesFactory, this);
            area.setAreaLayout(areaGridSettings);
            return area;
        }
    }
}