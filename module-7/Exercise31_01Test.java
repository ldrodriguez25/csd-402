import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;

public class Exercise31_01Test {

    public static void verify(Pane pane) {

        long count = pane.getChildren().stream()
            .filter(node -> node instanceof Circle)
            .count();

        if (count != 4) {
            throw new AssertionError("Expected exactly four circles.");
        }

        Circle red = (Circle) pane.lookup("#redcircle");
        Circle green = (Circle) pane.lookup("#greencircle");

        if (red == null || green == null) {
            throw new AssertionError("Circle IDs are missing.");
        }

        if (!Color.RED.equals(red.getFill())) {
            throw new AssertionError("Red circle test failed.");
        }

        if (!Color.GREEN.equals(green.getFill())) {
            throw new AssertionError("Green circle test failed.");
        }

        Circle white = (Circle) pane.getChildren().get(1);

        if (!Color.WHITE.equals(white.getFill())
                || !Color.BLACK.equals(white.getStroke())) {
            throw new AssertionError("White circle CSS test failed.");
        }

        System.out.println("Four circles verified.");
        System.out.println("CSS colors verified.");
    }
}
