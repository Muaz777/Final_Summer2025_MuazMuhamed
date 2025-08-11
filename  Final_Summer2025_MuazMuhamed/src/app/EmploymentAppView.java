package app;

import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.regex.Pattern;

public class EmploymentAppView {

    private final GridPane grid = new GridPane();
    private final TextField fullName = new TextField();
    private final TextField address = new TextField();
    private final TextField phone = new TextField();
    private final TextField email = new TextField();
    private final ToggleGroup genderGroup = new ToggleGroup();
    private final RadioButton male = new RadioButton("Male");
    private final RadioButton female = new RadioButton("Female");
    private final RadioButton other = new RadioButton("Other");
    private final ComboBox<String> education = new ComboBox<>();
    private final DatePicker availableDate = new DatePicker();
    private final TextField desiredPosition = new TextField();
    private final TextField salary = new TextField();
    private final ToggleGroup authGroup = new ToggleGroup();
    private final RadioButton authYes = new RadioButton("Yes");
    private final RadioButton authNo  = new RadioButton("No");
    private final ToggleGroup relGroup = new ToggleGroup();
    private final RadioButton relYes = new RadioButton("Yes");
    private final RadioButton relNo  = new RadioButton("No");
    private final TextField explanation = new TextField();
    private final Label status = new Label();

    public EmploymentAppView() {
        grid.setPadding(new Insets(20));
        grid.setHgap(16);
        grid.setVgap(12);
        ColumnConstraints c1 = new ColumnConstraints(180);
        ColumnConstraints c2 = new ColumnConstraints(260);
        ColumnConstraints c3 = new ColumnConstraints(160);
        ColumnConstraints c4 = new ColumnConstraints(260);
        grid.getColumnConstraints().addAll(c1, c2, c3, c4);

        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        ImageView logo = new ImageView(new Image(getClass().getResourceAsStream("/app/logo_placeholder.png")));
        logo.setFitHeight(40);
        logo.setPreserveRatio(true);
        Label title = new Label("Employment Application");
        title.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 24));
        header.getChildren().addAll(logo, title);
        grid.add(header, 0, 0, 4, 1);

        // Similar setup for fields omitted for brevity in this snippet
    }

    public GridPane getRoot() {
        return grid;
    }
}
