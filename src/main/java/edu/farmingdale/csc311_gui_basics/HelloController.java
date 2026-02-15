package edu.farmingdale.csc311_gui_basics;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Polyline;

public class HelloController {
    @FXML private Circle circleEyeLeft;
    @FXML private Circle circleEyeRight;

    @FXML private Circle circleHead;

    @FXML private Ellipse ellipseBody;

    @FXML private Polyline polylineEarLeft;
    @FXML private Polyline polylineEarRight;

    @FXML
    private void buttonMainClick() {
        Color eyeColor  = randomColor();
        Color bodyColor = randomColorDifferentFrom(eyeColor);
        Color headColor = randomColorDifferentFrom(eyeColor, bodyColor);

        circleEyeLeft.setFill(eyeColor);
        circleEyeRight.setFill(eyeColor);

        ellipseBody.setFill(bodyColor);

        polylineEarLeft.setFill(bodyColor);
        polylineEarRight.setFill(bodyColor);

        circleHead.setFill(headColor);
    }

    private static Color randomColor() {
        return Color.color(Math.random(), Math.random(), Math.random());
    }

    private static Color randomColorDifferentFrom(Color... others) {
        Color x;
        do {
            x = randomColor();
        } while (!isFarFromAll(x, others));
        return x;
    }

    private static boolean isFarFromAll(Color x, Color[] others) {
        for (Color c : others) {
            if (distance(x, c) < 0.35) return false;
        }
        return true;
    }

    private static double distance(Color a, Color b) {
        double dr = a.getRed()   - b.getRed();
        double dg = a.getGreen() - b.getGreen();
        double db = a.getBlue()  - b.getBlue();
        return Math.sqrt(dr*dr + dg*dg + db*db);
    }
}
