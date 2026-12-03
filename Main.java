import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Turtle farm = new Turtle();
        farm.up();
        farm.right(90);
        farm.forward(160);
        farm.left(90);
        farm.backward(20);
        farm.penColor("brown");
        farm.width(4);
        farm.down();
        for (int side = 0; side < 4; side++) {
            if (side % 2 == 0) {
                farm.forward(40);
            } else {
                farm.forward(50);
            }
            farm.left(90);
        }
        farm.up();
        farm.left(90);
        farm.forward(50);
        farm.right(90);
        farm.forward(20);
        farm.penColor("green");
        farm.width(4);
        for (int tier = 0; tier < 3; tier++) {
            double baseWidth = 180 - (tier * 40);
            farm.backward(baseWidth / 2.0);
            farm.down();
            for (int edge = 0; edge < 3; edge++) {
                farm.forward(baseWidth);
                farm.left(120);
            }
            farm.up();
            farm.forward(baseWidth / 2.0);
            farm.left(90);
            if (tier < 2) {
                farm.forward(baseWidth * 0.55);
            } else {
                farm.forward(baseWidth * 0.87);
            }
            farm.right(90);
        }
        farm.left(90);
        farm.forward(38);
        farm.right(90);

        farm.width(3);
        farm.right(108);
        farm.down();
        for (int point = 0; point < 5; point++) {
            if (point % 2 == 0) {
                farm.penColor("orange");
            } else {
                farm.penColor("red");
            }
            farm.forward(40);
            farm.left(144);
        }
        farm.up();
        farm.left(108);
        farm.backward(140);
        farm.right(90);
        farm.forward(110);
        farm.left(90);

        farm.penColor("blue");
        farm.width(2);
        farm.down();
        for (int arm = 0; arm < 6; arm++) {
            farm.forward(25);
            farm.backward(25);
            farm.left(60);
        }
        farm.up();
        farm.forward(280);
        farm.right(90);
        farm.forward(40);
        farm.left(90);
        farm.down();
        for (int arm = 0; arm < 6; arm++) {
            farm.forward(25);
            farm.backward(25);
            farm.left(60);
        }
        farm.up();
    }
}
