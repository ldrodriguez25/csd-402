import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Exercise31_01 extends Application {

    @Override
    public void start(Stage primaryStage) {

        Pane pane = new Pane();

        Rectangle rectangle = new Rectangle(16, 31, 70, 475);
        rectangle.setFill(null);
        rectangle.setStroke(javafx.scene.paint.Color.BLACK);
        rectangle.setStrokeWidth(5);

        Circle circle1 = new Circle(51, 157, 30);
        circle1.getStyleClass().add("plaincircle");

        Circle circle2 = new Circle(122, 157, 30);
        circle2.getStyleClass().add("plaincircle");

        Circle circle3 = new Circle(188, 157, 30);
        circle3.setId("redcircle");

        Circle circle4 = new Circle(254, 157, 30);
        circle4.setId("greencircle");

        pane.getChildren().addAll(
            rectangle, circle1, circle2, circle3, circle4
        );

        Scene scene = new Scene(pane, 300, 520);
        scene.getStylesheets().add(
            getClass().getResource("mystyle.css").toExternalForm()
        );

        primaryStage.setTitle("Exercise31_01");
        primaryStage.setScene(scene);
        primaryStage.show();

        pane.applyCss();

        Exercise31_01Test.verify(pane);

        System.out.println("All tests passed!");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
