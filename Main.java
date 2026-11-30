import java.awt.Color;

void main() {
    Turtle.setCanvasSize(600, 600);
    Turtle.bgcolor(new Color(8, 15, 32));

    Turtle t = new Turtle();
    t.hide();
    t.speed(2);

    Color sapphire = new Color(32, 98, 168);
    Color cyanIce  = new Color(80, 224, 255);
    Color paleIce  = new Color(190, 246, 255);
    Color snow     = new Color(245, 253, 255);
    Color gold     = new Color(218, 180, 102);

    /*
            . - ~ ~ - .
          /   . - ~ - . \
         |   |         | |
          \   ' - ~ - ' /
            ' - ~ ~ - '

       == This is the FFXII Arcane Double Ring (outer sapphire & inner gold circles). ==
    */
    t.penColor(sapphire);
    t.width(2);
    t.up();
    t.setPosition(0, 186, -5);
    t.down();
    double outerSide = 2 * 186 * Math.sin(Math.PI / 36);
    for (int i = 0; i < 36; i++) {
        t.forward(outerSide);
        t.right(10);
    }

    t.penColor(gold);
    t.width(1.5);
    t.up();
    t.setPosition(0, 176, -5);
    t.down();
    double innerSide = 2 * 176 * Math.sin(Math.PI / 36);
    for (int i = 0; i < 36; i++) {
        t.forward(innerSide);
        t.right(10);
    }

    /*
             / \
           /  _  \
          |  / \  |
          |  \_/  |
           \     /
             \ /

       == This is the Inner Crystal Hexagon pair connecting the 6 arms. ==
    */
    t.penColor(sapphire);
    t.width(1.5);
    t.up();
    t.setPosition(0, 110, -30);
    t.down();
    for (int i = 0; i < 6; i++) {
        t.forward(110);
        t.right(60);
    }

    t.penColor(cyanIce);
    t.width(1.8);
    t.up();
    t.setPosition(0, 65, -30);
    t.down();
    for (int i = 0; i < 6; i++) {
        t.forward(65);
        t.right(60);
    }

    /*
               /       /\
         -----<-------<  >o
               \       \/

       == This is a Secondary Frost & Gold Spire (repeated 6 times). ==
    */
    for (int i = 0; i < 6; i++) {
        t.up();
        t.setPosition(0, 0, i * 60);
        t.down();

        t.penColor(gold);
        t.width(1.5);
        t.forward(95);

        /*
               /
         -----<
               \

           == This is a V-barb frost pattern. ==
        */
        t.penColor(cyanIce);
        t.left(50);
        t.forward(26);
        t.backward(26);
        t.right(100);
        t.forward(26);
        t.backward(26);
        t.left(50);

        t.forward(40);

        /*
              /\
         ----<  >o
              \/

           == This is a golden diamond tip pattern. ==
        */
        t.penColor(gold);
        t.left(18);
        t.forward(24);
        t.right(36);
        t.forward(24);
        t.dot(cyanIce, 5);
        t.right(144);
        t.forward(24);
        t.right(36);
        t.forward(24);
    }

    /*
             o     o
              \   /      /\
         ------\ /------<-->o
              /   \      \/
             o     o

       == This is a Primary FFXII Snowflake Crystal Blade (repeated 6 times). ==
    */
    double tipSpine = 2 * 46 * Math.cos(Math.toRadians(15));
    for (int i = 0; i < 6; i++) {
        t.up();
        t.setPosition(0, 0, 30 + i * 60);
        t.down();

        /*
             o     o
              \   /
         --------------
              /   \
             o     o

           == This is the two-tier snowflake branch (pine needle) pattern. ==
        */
        // First tier branch
        t.penColor(cyanIce);
        t.width(2.6);
        t.forward(65);

        t.penColor(paleIce);
        t.width(2);
        t.left(60);
        t.forward(46);
        t.dot(snow, 4.5);
        t.backward(46);
        t.right(120);
        t.forward(46);
        t.dot(snow, 4.5);
        t.backward(46);
        t.left(60);

        // Second tier branch
        t.penColor(cyanIce);
        t.width(2.6);
        t.forward(45);

        t.penColor(paleIce);
        t.width(2);
        t.left(60);
        t.forward(34);
        t.dot(snow, 4);
        t.backward(34);
        t.right(120);
        t.forward(34);
        t.dot(snow, 4);
        t.backward(34);
        t.left(60);

        /*
               /\
         -----<-->o
               \/

           == This is the Ivalician crystal spearhead tip with a center spine. ==
        */
        t.penColor(snow);
        t.width(2.5);
        t.forward(30);

        t.forward(tipSpine);
        t.dot(cyanIce, 7);
        t.dot(gold, 3.5);
        t.backward(tipSpine);

        t.width(2.2);
        t.left(15);
        t.forward(46);
        t.right(30);
        t.forward(46);
        t.right(150);
        t.forward(46);
        t.right(30);
        t.forward(46);
        t.right(165);
    }

    /*
             /\
          \ /  \ /
         --< (o) >--
          / \  / \
             \/

       == This is the Central 6-Petalled Esper Lotus Core. ==
    */
    t.penColor(snow);
    t.width(2);
    for (int i = 0; i < 6; i++) {
        t.up();
        t.setPosition(0, 0, 30 + i * 60);
        t.down();
        t.left(22);
        t.forward(22);
        t.right(44);
        t.forward(22);
        t.right(136);
        t.forward(22);
        t.right(44);
        t.forward(22);
    }

    t.up();
    t.home();
    t.dot(cyanIce, 12);
    t.dot(gold, 6);
}
