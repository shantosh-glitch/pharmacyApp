package pharmacy;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class CheckoutDialog extends Dialog<Integer> {

    public CheckoutDialog(Medicine m) {
        setTitle("Checkout Medicine");

        DialogPane dp = getDialogPane();
        dp.setStyle(
            "-fx-background-color: #0f1923;" +
            "-fx-border-color: #00e5ff;" +
            "-fx-border-width: 1.5px;"
        );

        Label title = new Label("Checkout: " + m.getName());
        title.setFont(Font.font("Courier New", FontWeight.BOLD, 15));
        title.setTextFill(Color.web("#00e5ff"));

        Label stockInfo = new Label("Available Stock: " + m.getQuantity() + " units");
        stockInfo.setFont(Font.font("Courier New", 12));
        stockInfo.setTextFill(Color.web("#7a9bb5"));

        Label qtyLabel = new Label("Quantity to Dispense:");
        qtyLabel.setTextFill(Color.web("#c0d5ea"));
        qtyLabel.setFont(Font.font("Courier New", 13));

        Spinner<Integer> spinner = new Spinner<>(1, m.getQuantity(), 1);
        spinner.setEditable(true);
        spinner.setPrefWidth(120);

        Label priceLabel = new Label(String.format("Total: RM %.2f", m.getPrice()));
        priceLabel.setFont(Font.font("Courier New", FontWeight.BOLD, 13));
        priceLabel.setTextFill(Color.web("#39ff14"));

        spinner.valueProperty().addListener((obs, o, n) ->
            priceLabel.setText(String.format("Total: RM %.2f", n * m.getPrice()))
        );

        VBox content = new VBox(12, title, stockInfo, qtyLabel, spinner, priceLabel);
        content.setPadding(new Insets(20));
        dp.setContent(content);

        ButtonType checkoutBtn = new ButtonType("Confirm", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelBtn   = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dp.getButtonTypes().addAll(checkoutBtn, cancelBtn);

        setResultConverter(bt -> bt == checkoutBtn ? spinner.getValue() : null);
    }
}