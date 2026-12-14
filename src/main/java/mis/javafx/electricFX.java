package mis.javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class electricFX extends Application {

    @Override
    public void start(Stage stage) {

        Label title = new Label("電費計算器");
        title.getStyleClass().add("title");
        Label label = new Label("請輸入用電度數：");

        TextField input = new TextField();

        Button button = new Button("計算");

        Label result = new Label("電費：");
        result.getStyleClass().add("result");

        button.setOnAction(e -> {

            try {
                int units = Integer.parseInt(input.getText());

                if (units < 0) {
                    result.setText("度數不能小於 0！");
                    return;
                }

                Bill bill = new Bill();

                bill.setUnits(units);

                int fee = bill.getFee();

                result.setText("電費：" + fee + " 元");

            } catch (NumberFormatException ex) {
                result.setText("請輸入正確的整數！");
            }
        });

        VBox root = new VBox(15);

        root.getChildren().addAll(
                title,
                label,
                input,
                button,
                result
        );

        Scene scene = new Scene(root, 350, 280);

var css = getClass().getResource("/css/style.css");

if (css != null) {
    scene.getStylesheets().add(css.toExternalForm());
    System.out.println("CSS 載入成功！");
} else {
    System.out.println("找不到 style.css！");
}
        stage.setTitle("電費計算");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
