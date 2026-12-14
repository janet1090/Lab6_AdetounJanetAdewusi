
package lotto;

import java.util.Hashtable;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class LottoApp extends Application {

    // Store completed lotto runs
    private final Hashtable<Integer, String> runResults =
            new Hashtable<>();

    private int runCount = 0;

    @Override
    public void start(Stage stage) {

        // Input labels
        Label minLabel = new Label("Minimum Number:");
        Label maxLabel = new Label("Maximum Number:");
        Label quantityLabel = new Label("Quantity of Balls:");

        // Input fields
        TextField minField = new TextField();
        TextField maxField = new TextField();
        TextField quantityField = new TextField();

        // Generate button
        Button generateButton =
                new Button("Generate Lotto Numbers");

        // Output controls
        Label resultLabel = new Label("Latest Result: -");
        resultLabel.setWrapText(true);
        resultLabel.setMaxWidth(480);

        Label historyLabel = new Label("Run History:");

        TextArea historyArea = new TextArea();
        historyArea.setEditable(false);
        historyArea.setPrefRowCount(5);
        historyArea.setWrapText(true);

        Label statusLabel = new Label("Status: Ready");
        statusLabel.setWrapText(true);
        statusLabel.setMaxWidth(480);

        Label countLabel = new Label("Completed Runs: 0/5");

        // Button event handling
        generateButton.setOnAction(event -> {

            // Check maximum number of runs
            if (runCount >= 5) {
                statusLabel.setText(
                        "Maximum of five runs reached.");
                return;
            }

            try {

                // Read user inputs
                int min = Integer.parseInt(
                        minField.getText().trim());

                int max = Integer.parseInt(
                        maxField.getText().trim());

                int quantity = Integer.parseInt(
                        quantityField.getText().trim());

                // Validate minimum and maximum
                if (min < 0 || min > 100
                        || max < 0 || max > 100) {

                    throw new IllegalArgumentException(
                            "Numbers must be between 0 and 100.");
                }

                if (min > max) {
                    throw new IllegalArgumentException(
                            "Minimum cannot exceed maximum.");
                }

                // Validate quantity
                if (quantity <= 0) {
                    throw new IllegalArgumentException(
                            "Quantity must be positive.");
                }

                if (quantity > (max - min + 1)) {
                    throw new IllegalArgumentException(
                            "Quantity exceeds available unique numbers.");
                }

                // Prevent overlapping runs
                generateButton.setDisable(true);

                statusLabel.setText(
                        "Generating and saving lotto numbers...");

                // Create background task
                LottoTask task = new LottoTask(
                        min, max, quantity,

                        // Successful database save
                        result -> {

                            runCount++;

                            // Store result in Hashtable
                            runResults.put(runCount, result);

                            resultLabel.setText(
                                    "Latest Result: " + result);

                            // Retrieve results from Hashtable
                            historyArea.clear();

                            for (int i = 1; i <= runCount; i++) {

                                historyArea.appendText(
                                        "Run " + i + ": "
                                        + runResults.get(i)
                                        + "\n");
                            }

                            countLabel.setText(
                                    "Completed Runs: "
                                    + runCount + "/5");

                            if (runCount == 5) {

                                statusLabel.setText(
                                        "Run 5 saved successfully. "
                                        + "Maximum of five runs reached.");

                            } else {

                                statusLabel.setText(
                                        "Run " + runCount
                                        + " successfully saved to database.");
                            }

                            generateButton.setDisable(false);
                        },

                        // Handle worker thread errors
                        error -> {

                            statusLabel.setText(error);

                            generateButton.setDisable(false);
                        }
                );

                // Start background thread
                Thread thread = new Thread(task);
                thread.start();

            } catch (NumberFormatException e) {

                statusLabel.setText(
                        "Please enter valid whole numbers in all fields.");

            } catch (IllegalArgumentException e) {

                statusLabel.setText(e.getMessage());
            }
        });

        // Create GridPane layout
        GridPane grid = new GridPane();

        grid.setPadding(new Insets(20));
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);

        grid.add(minLabel, 0, 0);
        grid.add(minField, 1, 0);

        grid.add(maxLabel, 0, 1);
        grid.add(maxField, 1, 1);

        grid.add(quantityLabel, 0, 2);
        grid.add(quantityField, 1, 2);

        grid.add(generateButton, 0, 3, 2, 1);
        grid.add(resultLabel, 0, 4, 2, 1);
        grid.add(historyLabel, 0, 5, 2, 1);
        grid.add(historyArea, 0, 6, 2, 1);
        grid.add(countLabel, 0, 7, 2, 1);
        grid.add(statusLabel, 0, 8, 2, 1);
resultLabel.setId("result-label");
statusLabel.setId("status-label");
countLabel.setId("count-label");
        // Create scene and display stage
        Label titleLabel = new Label("LOTTO STUDIO");
titleLabel.setId("title-label");

Label subtitleLabel = new Label(
        "Secure Random Number Generator");
subtitleLabel.setId("subtitle-label");

Label footerLabel = new Label(
        "Developed by Adetoun Janet Adewusi | COMP228");
footerLabel.setId("footer-label");

javafx.scene.layout.VBox root =
        new javafx.scene.layout.VBox(
                10, titleLabel, subtitleLabel,
                grid, footerLabel);

root.setAlignment(Pos.CENTER);
root.setPadding(new Insets(20));

Scene scene = new Scene(root, 650, 680);
scene.getStylesheets().add(
        getClass().getResource("style.css")
                .toExternalForm()
);
        stage.setTitle("JavaFX Lotto Number Generator");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
