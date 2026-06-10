package main;

import object.OBJ_Boots;
import object.OBJ_Chest;
import object.OBJ_Door;
import object.OBJ_Key;

public class AssetSetter {
 GamePanel gp;

    public AssetSetter(GamePanel gp) {
    this.gp = gp;
    }
    // I figure both coordinates are a step behind for both x and y therefore minus 1 of actual coordinate
    public void setObject () {
        gp.obj[0] = new OBJ_Key();
        gp.obj[0].worldX = 14 * gp.tileSize; // X origin
        gp.obj[0].worldY = 8 * gp.tileSize; // Y origin

        gp.obj[1] = new OBJ_Chest();
        gp.obj[1].worldX = 17 * gp.tileSize; // X origin
        gp.obj[1].worldY = 28 * gp.tileSize; // Y origin

        gp.obj[2] = new OBJ_Door();
        gp.obj[2].worldX = 14 * gp.tileSize;  
        gp.obj[2].worldY = 11 * gp.tileSize;
        
        gp.obj[3] = new OBJ_Chest();
        gp.obj[3].worldX = 13 * gp.tileSize;  // -1 of coodinate 14
        gp.obj[3].worldY = 8 * gp.tileSize; // -1 of coordinate 9

        gp.obj[4] = new OBJ_Chest();
        gp.obj[4].worldX = 16 * gp.tileSize;  
        gp.obj[4].worldY = 28 * gp.tileSize;
        
        gp.obj[5] = new OBJ_Door();
        gp.obj[5].worldX = 17 * gp.tileSize;  
        gp.obj[5].worldY = 39 * gp.tileSize;

        gp.obj[6] = new OBJ_Door();
        gp.obj[6].worldX = 22 * gp.tileSize;  
        gp.obj[6].worldY = 39 * gp.tileSize;

        gp.obj[7] = new OBJ_Door();
        gp.obj[7].worldX = 31 * gp.tileSize;  
        gp.obj[7].worldY = 39 * gp.tileSize;

        gp.obj[8] = new OBJ_Chest();
        gp.obj[8].worldX = 17 * gp.tileSize;  
        gp.obj[8].worldY = 37 * gp.tileSize;
        
        gp.obj[9] = new OBJ_Chest();
        gp.obj[9].worldX = 22 * gp.tileSize;  
        gp.obj[9].worldY = 37 * gp.tileSize;

        gp.obj[10] = new OBJ_Key();
        gp.obj[10].worldX = 22 * gp.tileSize;  
        gp.obj[10].worldY = 28 * gp.tileSize;

        gp.obj[11] = new OBJ_Boots();
        gp.obj[11].worldX = 22 * gp.tileSize;  
        gp.obj[11].worldY = 29 * gp.tileSize;

        gp.obj[12] = new OBJ_Key();
        gp.obj[12].worldX = 22 * gp.tileSize;
        gp.obj[12].worldY = 27 * gp.tileSize;

        

        
    }
}
