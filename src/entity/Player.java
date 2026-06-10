package entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import main.GamePanel;
import main.KeyHandler;


public final class Player extends Entity {

    GamePanel gp;
    KeyHandler keyH;
    int hasKey = 0;

    public final int screenX;
    public final int screenY;

    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;

        screenX = gp.screenWidth / 2 - (gp.tileSize / 2);// centers the player character model
        screenY = gp.screenHeight / 2 - (gp.tileSize / 2); // centers the player character model

        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 30;
        solidArea.height = 30;

        setDefaultValues();
        getPlayerImage();

    }

    public void setDefaultValues() {

        worldX = gp.tileSize * 19;
        worldY = gp.tileSize * 28;

        speed = 5; // speed hack, 10 is max speed fairness of max character. change must be 4
        direction = "up"; // starting position
    }

    public void getPlayerImage() {
        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/res/player/Saunters_Up_1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/res/player/Saunters_Up_2.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/res/player/Saunters_Down_1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/res/player/Saunters_Down_2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/res/player/Saunters_Left_1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/res/player/Saunters_Left_2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/res/player/Saunters_Right_1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/res/player/Saunters_Right_2.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update() {
        if (keyH.upPressed == true || keyH.downPressed == true ||
                keyH.leftPressed == true || keyH.rightPressed == true) {
            if (keyH.upPressed == true) {
                direction = "up";

            } else if (keyH.downPressed == true) {
                direction = "down";

            } else if (keyH.leftPressed == true) {
                direction = "left";

            } else if (keyH.rightPressed == true) {
                direction = "right";

            }
            // check tile collisions
            collisionOn = false;
            gp.cChecker.checkTile(this);

            // check object collision
            int objIndex = gp.cChecker.checkObject(this, true);
            pickUpObject(objIndex);
            // if false player cant move
            if (collisionOn == false) {
                switch (direction) {
                    case "up":
                        worldY -= speed;
                        break;
                    case "down":
                        worldY += speed;
                        break;
                    case "left":
                        worldX -= speed;
                        break;
                    case "right":
                        worldX += speed;
                        break;
                }
            }
            spriteCounter++;
            if (spriteCounter > 12) {
                if (spriteNum == 1) {
                    spriteNum = 2;
                } else if (spriteNum == 2) {
                    spriteNum = 1;
                }
                spriteCounter = 0;
            }

        }

    }
    public void pickUpObject(int i) {
        
        if (i != 999) {

            String objectName = gp.obj[i].name;

            switch (objectName) {
                case "Key":
               hasKey++;
                gp.obj[i] = null;
                break;
                case "Door":
                if(hasKey > 0) {
                    gp.obj[i] = null;
                    hasKey--;
                }
                break;
                
            }
        }
    }

    public void draw(Graphics2D g2) {
        // g2.setColor(Color.white);
        // g2.fillRect(x, y, gp.tileSize, gp.tileSize);
        BufferedImage image = null;

        switch (direction) {
            case "up":
                if (spriteNum == 1) {
                    image = up1;
                }
                if (spriteNum == 2) {
                    image = up2;
                }

                break;

            case "down":
                if (spriteNum == 1) {
                    image = down1;
                }
                if (spriteNum == 2) {
                    image = down2;
                }

                break;

            case "left":
                if (spriteNum == 1) {
                    image = left1;
                }
                if (spriteNum == 2) {
                    image = left2;
                }

                break;

            case "right":
                if (spriteNum == 1) {
                    image = right1;
                }
                if (spriteNum == 2) {
                    image = right2;
                }

                break;

        }

        g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
    }
}
