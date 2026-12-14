package lotto;

import java.util.List;
import java.sql.SQLException;
import javafx.application.Platform;
import java.util.function.Consumer;

public class LottoTask implements Runnable {

    private final int min;
    private final int max;
    private final int quantity;

    private final Consumer<String> onSuccess;
    private final Consumer<String> onError;

    public LottoTask(int min, int max, int quantity,
            Consumer<String> onSuccess,
            Consumer<String> onError) {

        this.min = min;
        this.max = max;
        this.quantity = quantity;
        this.onSuccess = onSuccess;
        this.onError = onError;
    }

    @Override
    public void run() {

        try {

            // Generate unique lotto numbers
            List<Integer> numbers =
                    RandomNos.generateLottoNumbers(
                            quantity, min, max);

            // Format numbers as comma-separated values
            String result = numbers.toString()
                    .replace("[", "")
                    .replace("]", "");

            // Save result to database
            LottoDAO dao = new LottoDAO();

            dao.insertResult(min, max, quantity, result);

            // Update JavaFX after successful database save
            Platform.runLater(() -> {
                onSuccess.accept(result);
            });

        } catch (SQLException e) {

            Platform.runLater(() -> {
                onError.accept(
                        "Database error: " + e.getMessage());
            });

        } catch (Exception e) {

            Platform.runLater(() -> {
                onError.accept(
                        "Error: " + e.getMessage());
            });
        }
    }
}
