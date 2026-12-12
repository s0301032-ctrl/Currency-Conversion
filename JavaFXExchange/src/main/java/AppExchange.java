import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * 畫面程式：讀取輸入、呼叫 Exchange 計算、顯示結果。
 */
public class AppExchange extends Application {

    private final Exchange exchange = new Exchange();

    @Override
    public void start(Stage stage) {
        Label lblTitle = new Label("匯率換算");
        lblTitle.getStyleClass().add("title");

        Label lblAmount = new Label("外幣金額：");
        TextField txtAmount = new TextField();
        txtAmount.setPromptText("例如 100");

        Label lblRate = new Label("匯率：");
        TextField txtRate = new TextField();
        txtRate.setPromptText("例如 32.5");

        Button btnConvert = new Button("換算");
        Label lblResult = new Label("結果會顯示在這裡");
        lblResult.setId("result");

        btnConvert.setOnAction(e -> {
            lblResult.getStyleClass().remove("error");
            try {
                double amount = Double.parseDouble(txtAmount.getText().trim());
                double rate = Double.parseDouble(txtRate.getText().trim());

                // 擋掉 NaN、Infinity 這類 parseDouble 也會接受的字串
                if (!Double.isFinite(amount) || !Double.isFinite(rate)) {
                    throw new NumberFormatException();
                }
                if (amount < 0 || rate <= 0) {
                    showError(lblResult, "金額不能是負數，匯率要大於 0！");
                    return;
                }

                exchange.setAmount(amount);
                exchange.setRate(rate);
                lblResult.setText(exchange.toTWD() + " 元");
            } catch (NumberFormatException ex) {
                showError(lblResult, "請輸入數字！");
            }
        });

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(25));
        grid.setAlignment(Pos.CENTER);

        grid.add(lblTitle, 0, 0, 2, 1);
        grid.add(lblAmount, 0, 1);
        grid.add(txtAmount, 1, 1);
        grid.add(lblRate, 0, 2);
        grid.add(txtRate, 1, 2);
        grid.add(btnConvert, 0, 3, 2, 1);
        grid.add(lblResult, 0, 4, 2, 1);
        GridPane.setHalignment(lblTitle, HPos.CENTER);
        GridPane.setHalignment(btnConvert, HPos.CENTER);
        GridPane.setHalignment(lblResult, HPos.CENTER);

        Scene scene = new Scene(grid, 340, 320);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("匯率換算");
        stage.setScene(scene);
        stage.show();
    }

    private void showError(Label label, String message) {
        label.setText(message);
        if (!label.getStyleClass().contains("error")) {
            label.getStyleClass().add("error");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
