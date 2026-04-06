package pharmacy;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import java.time.LocalDate;

public class MedicineDialog extends Dialog<Medicine> {

    private TextField nameField, categoryField, quantityField, priceField, supplierField;
    private DatePicker expiryPicker;
    private Medicine existing;

    public MedicineDialog(Medicine existing) {
        this.existing = existing;
        buildUI();
    }

    private void buildUI() {
        setTitle(existing == null ? "Add New Medicine" : "Edit Medicine");

        DialogPane dp = getDialogPane();
        dp.setPrefWidth(480);
        dp.setStyle(
            "-fx-background-color: #96c3f0;" +
            "-fx-border-color: #00e5ff;" +
            "-fx-border-width: 1.5px;"
        );

        Label title = new Label(existing == null ? "Add New Medicine" : "Edit Medicine");
        title.setFont(Font.font("Courier New", FontWeight.BOLD, 16));
        title.setTextFill(Color.web("#00e5ff"));
        title.setPadding(new Insets(10, 0, 15, 0));

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(14);
        grid.setPadding(new Insets(5, 20, 10, 20));

        nameField     = styledField("e.g. Paracetamol 500mg");
        categoryField = styledField("e.g. Analgesic");
        quantityField = styledField("e.g. 100");
        priceField    = styledField("e.g. 5.50");
        supplierField = styledField("e.g. MediSupply Co.");
        expiryPicker  = new DatePicker(LocalDate.now().plusMonths(6));

        grid.add(label("Medicine Name"), 0, 0); grid.add(nameField, 1, 0);
        grid.add(label("Category"),      0, 1); grid.add(categoryField, 1, 1);
        grid.add(label("Quantity"),      0, 2); grid.add(quantityField, 1, 2);
        grid.add(label("Price"),         0, 3); grid.add(priceField, 1, 3);
        grid.add(label("Expiry Date"),   0, 4); grid.add(expiryPicker, 1, 4);
        grid.add(label("Supplier"),      0, 5); grid.add(supplierField, 1, 5);

        if (existing != null) {
            nameField.setText(existing.getName());
            categoryField.setText(existing.getCategory());
            quantityField.setText(String.valueOf(existing.getQuantity()));
            priceField.setText(String.valueOf(existing.getPrice()));
            expiryPicker.setValue(existing.getExpiryDate());
            supplierField.setText(existing.getSupplier());
        }

        VBox content = new VBox(10, title, grid);
        content.setPadding(new Insets(20));
        dp.setContent(content);

        ButtonType saveBtn   = new ButtonType(existing == null ? "Add" : "Save", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelBtn = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dp.getButtonTypes().addAll(saveBtn, cancelBtn);

        setResultConverter(bt -> {
            if (bt == saveBtn) {
                try {
                    Medicine m = existing != null ? existing : new Medicine();
                    m.setName(nameField.getText().trim());
                    m.setCategory(categoryField.getText().trim());
                    m.setQuantity(Integer.parseInt(quantityField.getText().trim()));
                    m.setPrice(Double.parseDouble(priceField.getText().trim()));
                    m.setExpiryDate(expiryPicker.getValue());
                    m.setSupplier(supplierField.getText().trim());
                    return m;
                } catch (Exception e) {
                    new Alert(Alert.AlertType.ERROR, "Invalid input. Check all fields.").showAndWait();
                    return null;
                }
            }
            return null;
        });
    }

    private Label label(String text) {
        Label l = new Label(text);
        l.setTextFill(Color.web("#114d7b"));
        l.setFont(Font.font("Courier New", 12));
        return l;
    }

    private TextField styledField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setPrefWidth(250);
        tf.setStyle(
            "-fx-background-color: #235da4; -fx-text-fill: #e0eaf5; " +
            "-fx-prompt-text-fill: #3a5068; -fx-border-color: #2a3f55; " +
            "-fx-border-radius: 6px; -fx-background-radius: 6px; -fx-padding: 7 10;"
        );
        return tf;
    }
}