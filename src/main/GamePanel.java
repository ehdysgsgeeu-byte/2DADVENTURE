package main;

// HANDLES INTERNAL GAMELOOP DANGEROUS IF TAMPERED
import entity.Player;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import object.SuperObject;
import tile.TileManager;


// The game panel
public class GamePanel extends JPanel implements Runnable {

// Screen settings
final int originalTileSize = 16; // 16 x16 tile
final int scale = 3; // helps with pc resolutions of any type
// because of this originalTileSize x scale bcomes 48 your ingame model is 48 pixels!!

public final int tileSize = originalTileSize * scale; // 48 x 48 will display game screen

// how many tiles will display total screen size

public final int maxScreenCol = 16; // total Column size
public final int maxScreenRow = 12; //total row size

// total game screen size:
public final int screenWidth = tileSize * maxScreenCol; //48 x 16 768
public final int screenHeight = tileSize * maxScreenRow;// 48 x 12 576
// settings for world
public final int maxWorldCol = 50;
public final int maxWorldRow = 50;
public final int worldWidth = tileSize * maxWorldCol;
public final int worldHeight = tileSize * maxWorldRow;
// FPS
int FPS = 60;

TileManager tileM = new TileManager(this);

KeyHandler keyH = new KeyHandler(); // instantiated key
Thread gameThread; // something you can start and stop, once it starts it will keep your program running useful like animation
public CollisionChecker cChecker = new CollisionChecker(this);
public AssetSetter aSetter = new AssetSetter(this);
public Player player = new Player(this,keyH); 
public SuperObject obj[] = new SuperObject[10];

public GamePanel(){
    System.setProperty("sun.java2d.opengl", "true"); // stops black flickers during gameplay.... hope
    this.setPreferredSize(new Dimension(screenWidth, screenHeight));
    this.setBackground(Color.black);
    this.setDoubleBuffered(true);
    this.addKeyListener(keyH);
    this.setFocusable(true);
}

public void setupGame () {
    aSetter.setObject();

}
public void startGameThread() {
    gameThread = new Thread(this); // passes all that is the within the gamepanel
    gameThread.start(); // automatic call to run result
}
    @Override // use to create a thread automatically called run result , gameplay result 
    public void run() {

        double drawInterval = 1000000000/FPS;
double delta = 0;
long lastTime = System.nanoTime();
long currentTime;
long timer = 0;
int drawCount = 0;

while(gameThread != null) {

    currentTime = System.nanoTime();
delta += (currentTime - lastTime) / drawInterval;
timer +=(currentTime - lastTime);
lastTime = currentTime;

if(delta >= 1) {
update();
repaint();

delta--;
drawCount++;
}
if (timer >= 1000000000) {
    System.out.println("FPS: " + drawCount);
    drawCount = 0;
    timer = 0;
}
}
    }
    public void update () {
       player.update();
        
    }
@Override
    public void paintComponent (Graphics g) {
        super.paintComponent(g);

        Graphics2D g2  = (Graphics2D)g;
        // tile
        tileM.draw(g2);
        // object
        for (int i = 0; i <obj.length; i++) {
            if(obj[i] != null) {
                obj[i].draw(g2, this);
            }
        }
        // player
       player.draw(g2);

        g2.dispose(); // saves memory
    }
}
