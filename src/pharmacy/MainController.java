package pharmacy;

import javafx.application.Platform;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

public class MainController extends BorderPane {

    private MedicineDAO dao = new MedicineDAO();
    private ObservableList<Medicine> medicineList = FXCollections.observableArrayList();
    private TableView<Medicine> table;
    private TextField searchField;
    private Label statusLabel;
    private Label totalLabel, expiredLabel, expiringSoonLabel, lowStockLabel;

    public MainController() {
        setStyle("-fx-background-color: #0a1520;");
        setTop(buildHeader());
        setLeft(buildSidebar());
        setCenter(buildMainContent());
        setBottom(buildStatusBar());
        loadData();
    }

    private HBox buildHeader() {
        HBox header = new HBox();
        header.setPadding(new Insets(18, 30, 18, 30));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle("-fx-background-color: #0f1f2e; -fx-border-color: #1a3a55; -fx-border-width: 0 0 1 0;");

        Label logo = new Label("⚕");
        logo.setFont(Font.font(28));
        logo.setTextFill(Color.web("#00e5ff"));

        VBox titleBox = new VBox(2);
        Label appName = new Label("PharmaCare");
        appName.setFont(Font.font("Courier New", FontWeight.BOLD, 22));
        appName.setTextFill(Color.web("#00e5ff"));
        Label subtitle = new Label("Pharmacy Inventory Management System");
        subtitle.setFont(Font.font("Courier New", 11));
        subtitle.setTextFill(Color.web("#3a6a8a"));
        titleBox.getChildren().addAll(appName, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label dateLabel = new Label(LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy")));
        dateLabel.setFont(Font.font("Courier New", 12));
        dateLabel.setTextFill(Color.web("#4a7a9a"));

        HBox logoTitle = new HBox(10, logo, titleBox);
        logoTitle.setAlignment(Pos.CENTER_LEFT);
        header.getChildren().addAll(logoTitle, spacer, dateLabel);
        return header;
    }

    private VBox buildSidebar() {
        VBox sidebar = new VBox(16);
        sidebar.setPadding(new Insets(24, 16, 24, 16));
        sidebar.setPrefWidth(200);
        sidebar.setStyle("-fx-background-color: #0d1d2d; -fx-border-color: #1a3a55; -fx-border-width: 0 1 0 0;");

        Label sectionLabel = new Label("OVERVIEW");
        sectionLabel.setFont(Font.font("Courier New", FontWeight.BOLD, 10));
        sectionLabel.setTextFill(Color.web("#2a5a7a"));

        totalLabel        = statCard("Total Medicines", "0", "#00e5ff");
        expiredLabel      = statCard("Expired", "0", "#ff4444");
        expiringSoonLabel = statCard("Expiring Soon", "0", "#ffaa00");
        lowStockLabel     = statCard("Low Stock", "0", "#ff6b35");

        Button alertBtn   = sidebarBtn("Check Alerts", "#ffaa00");
        Button refreshBtn = sidebarBtn("Refresh", "#00e5ff");

        alertBtn.setOnAction(e -> checkAlerts());
        refreshBtn.setOnAction(e -> loadData());

        sidebar.getChildren().addAll(sectionLabel, totalLabel, expiredLabel,
                expiringSoonLabel, lowStockLabel, new Separator(), alertBtn, refreshBtn);
        return sidebar;
    }

    private Label statCard(String title, String value, String color) {
        Label card = new Label(title + "\n" + value);
        card.setFont(Font.font("Courier New", 12));
        card.setTextFill(Color.web(color));
        card.setStyle(
            "-fx-background-color: #12233a; -fx-border-color: " + color + "55;" +
            "-fx-border-width: 1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10 14;"
        );
        card.setMaxWidth(Double.MAX_VALUE);
        return card;
    }

    private Button sidebarBtn(String text, String color) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setFont(Font.font("Courier New", 12));
        btn.setStyle(
            "-fx-background-color: transparent; -fx-text-fill: " + color + ";" +
            "-fx-border-color: " + color + "66; -fx-border-radius: 8; -fx-padding: 8 12; -fx-cursor: hand;"
        );
        return btn;
    }

    private VBox buildMainContent() {
        VBox content = new VBox(16);
        content.setPadding(new Insets(20, 24, 20, 24));

        searchField = new TextField();
        searchField.setPromptText("Search by name, category or supplier...");
        searchField.setPrefWidth(300);
        searchField.setStyle(
            "-fx-background-color: #12233a; -fx-text-fill: #c0d8f0;" +
            "-fx-prompt-text-fill: #2a5a7a; -fx-border-color: #1a3f60;" +
            "-fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 9 14; -fx-font-size: 13;"
        );
        searchField.textProperty().addListener((obs, o, n) -> filterTable(n));

        Button addBtn      = actionBtn("Add",      "#00e5ff");
        Button editBtn     = actionBtn("Edit",     "#7a9bb5");
        Button deleteBtn   = actionBtn("Delete",   "#ff4444");
        Button checkoutBtn = actionBtn("Checkout", "#39ff14");

        addBtn.setOnAction(e -> handleAdd());
        editBtn.setOnAction(e -> handleEdit());
        deleteBtn.setOnAction(e -> handleDelete());
        checkoutBtn.setOnAction(e -> handleCheckout());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox toolbar = new HBox(10, searchField, spacer, addBtn, editBtn, deleteBtn, checkoutBtn);
        toolbar.setAlignment(Pos.CENTER_LEFT);

        table = buildTable();
        VBox.setVgrow(table, Priority.ALWAYS);

        content.getChildren().addAll(toolbar, table);
        return content;
    }

    private Button actionBtn(String text, String color) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Courier New", FontWeight.BOLD, 12));
        btn.setStyle(
            "-fx-background-color: transparent; -fx-text-fill: " + color + ";" +
            "-fx-border-color: " + color + "; -fx-border-radius: 8; -fx-background-radius: 8;" +
            "-fx-padding: 8 16; -fx-cursor: hand;"
        );
        return btn;
    }

    @SuppressWarnings("unchecked")
    private TableView<Medicine> buildTable() {
        TableView<Medicine> tv = new TableView<>(medicineList);
        tv.setStyle("-fx-background-color: #0d1d2d; -fx-border-color: #1a3a55;");
        tv.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tv.setPlaceholder(new Label("No medicines found."));

        tv.getColumns().addAll(
            col("ID",          "id",         50),
            col("Name",        "name",       180),
            col("Category",    "category",   120),
            col("Quantity",    "quantity",   80),
            col("Price",       "price",      90),
            col("Expiry Date", "expiryDate", 110),
            col("Supplier",    "supplier",   150),
            statusCol()
        );

        tv.setRowFactory(t -> new TableRow<Medicine>() {
            @Override
            protected void updateItem(Medicine m, boolean empty) {
                super.updateItem(m, empty);
                if (m == null || empty)          setStyle("-fx-background-color: #0d1d2d;");
                else if (m.isExpired())          setStyle("-fx-background-color: #2a0a0a;");
                else if (m.isExpiringSoon(30))   setStyle("-fx-background-color: #2a1e00;");
                else if (m.isLowStock(10))       setStyle("-fx-background-color: #1a1500;");
                else                             setStyle("-fx-background-color: #0d1d2d;");
            }
        });

        return tv;
    }

    private <T> TableColumn<Medicine, T> col(String title, String prop, int minWidth) {
        TableColumn<Medicine, T> c = new TableColumn<>(title);
        c.setCellValueFactory(new PropertyValueFactory<>(prop));
        c.setMinWidth(minWidth);
        return c;
    }

    private TableColumn<Medicine, String> statusCol() {
        TableColumn<Medicine, String> c = new TableColumn<>("Status");
        c.setMinWidth(110);
        c.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setText(null);
                } else {
                    Medicine m = getTableRow().getItem();
                    if (m.isExpired())           { setText("EXPIRED");    setTextFill(Color.web("#ff4444")); }
                    else if (m.isExpiringSoon(30)){ setText("EXP SOON");  setTextFill(Color.web("#ffaa00")); }
                    else if (m.isLowStock(10))   { setText("LOW STOCK");  setTextFill(Color.web("#ff6b35")); }
                    else                         { setText("OK");         setTextFill(Color.web("#39ff14")); }
                    setFont(Font.font("Courier New", FontWeight.BOLD, 11));
                }
            }
        });
        return c;
    }

    private HBox buildStatusBar() {
        HBox bar = new HBox();
        bar.setPadding(new Insets(8, 20, 8, 20));
        bar.setStyle("-fx-background-color: #0d1d2d; -fx-border-color: #1a3a55; -fx-border-width: 1 0 0 0;");
        statusLabel = new Label("Ready.");
        statusLabel.setFont(Font.font("Courier New", 11));
        statusLabel.setTextFill(Color.web("#3a6a8a"));
        bar.getChildren().add(statusLabel);
        return bar;
    }

    private void loadData() {
        try {
            List<Medicine> all = dao.getAllMedicines();
            medicineList.setAll(all);
            long expired = all.stream().filter(Medicine::isExpired).count();
            long soon    = all.stream().filter(m -> m.isExpiringSoon(30)).count();
            long low     = all.stream().filter(m -> m.isLowStock(10)).count();
            totalLabel.setText("Total Medicines\n" + all.size());
            expiredLabel.setText("Expired\n" + expired);
            expiringSoonLabel.setText("Expiring Soon\n" + soon);
            lowStockLabel.setText("Low Stock\n" + low);
            setStatus("Loaded " + all.size() + " medicines.");
        } catch (SQLException e) {
            showError("Failed to load: " + e.getMessage());
        }
    }

    private void filterTable(String keyword) {
        try {
            if (keyword == null || keyword.isBlank())
                medicineList.setAll(dao.getAllMedicines());
            else
                medicineList.setAll(dao.searchMedicines(keyword));
        } catch (SQLException e) {
            showError("Search error: " + e.getMessage());
        }
    }

    private void checkAlerts() {
        try {
            List<Medicine> expired = dao.getExpiredMedicines();
            List<Medicine> soon    = dao.getExpiringSoon(30);
            StringBuilder sb = new StringBuilder();
            if (!expired.isEmpty()) {
                sb.append("EXPIRED (").append(expired.size()).append("):\n");
                expired.forEach(m -> sb.append("  - ").append(m.getName()).append(" | ").append(m.getExpiryDate()).append("\n"));
                sb.append("\n");
            }
            if (!soon.isEmpty()) {
                sb.append("EXPIRING WITHIN 30 DAYS (").append(soon.size()).append("):\n");
                soon.forEach(m -> sb.append("  - ").append(m.getName()).append(" | ").append(m.getExpiryDate()).append("\n"));
            }
            if (sb.isEmpty()) showInfo("All Clear!", "No expired or expiring medicines.");
            else showInfo("Expiry Alerts", sb.toString());
        } catch (SQLException e) {
            showError("Alert check failed: " + e.getMessage());
        }
    }

    private void handleAdd() {
        new MedicineDialog(null).showAndWait().ifPresent(m -> {
            try {
                dao.addMedicine(m);
                loadData();
                setStatus("Added: " + m.getName());
            } catch (SQLException e) { showError("Add failed: " + e.getMessage()); }
        });
    }

    private void handleEdit() {
        Medicine selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { showInfo("Select a medicine", "Please select a medicine to edit."); return; }
        new MedicineDialog(selected).showAndWait().ifPresent(m -> {
            try {
                dao.updateMedicine(m);
                loadData();
                setStatus("Updated: " + m.getName());
            } catch (SQLException e) { showError("Update failed: " + e.getMessage()); }
        });
    }

    private void handleDelete() {
        Medicine selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { showInfo("Select a medicine", "Please select a medicine to delete."); return; }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete \"" + selected.getName() + "\"?", ButtonType.YES, ButtonType.NO);
        confirm.showAndWait().ifPresent(bt -> {
            if (bt == ButtonType.YES) {
                try {
                    dao.deleteMedicine(selected.getId());
                    loadData();
                    setStatus("Deleted: " + selected.getName());
                } catch (SQLException e) { showError("Delete failed: " + e.getMessage()); }
            }
        });
    }

    private void handleCheckout() {
        Medicine selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { showInfo("Select a medicine", "Please select a medicine to checkout."); return; }
        if (selected.isExpired()) { showError("Cannot checkout expired medicine!"); return; }
        new CheckoutDialog(selected).showAndWait().ifPresent(qty -> {
            try {
                boolean ok = dao.checkoutMedicine(selected.getId(), qty);
                if (ok) {
                    loadData();
                    setStatus(String.format("Checked out %d x %s | Total: RM %.2f",
                            qty, selected.getName(), qty * selected.getPrice()));
                } else showError("Not enough stock!");
            } catch (SQLException e) { showError("Checkout failed: " + e.getMessage()); }
        });
    }

    private void setStatus(String msg) {
        Platform.runLater(() -> statusLabel.setText("▸ " + msg));
    }

    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK).showAndWait();
    }

    private void showInfo(String header, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(header);
        a.showAndWait();
    }
}