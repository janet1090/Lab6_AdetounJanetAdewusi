package lotto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LottoDAO {

    public void insertResult(int min, int max,
            int quantity, String numbers)
            throws SQLException {

        String sql = "INSERT INTO lotto_results "
                + "(minimum_number, maximum_number, "
                + "quantity, generated_numbers) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt =
                     conn.prepareStatement(sql)) {

            stmt.setInt(1, min);
            stmt.setInt(2, max);
            stmt.setInt(3, quantity);
            stmt.setString(4, numbers);

            int rows = stmt.executeUpdate();

            if (rows != 1) {
                throw new SQLException(
                        "Failed to save lotto result.");
            }
        }
    }
}
