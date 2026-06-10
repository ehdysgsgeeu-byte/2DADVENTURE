package object;

import java.io.IOException;
import javax.imageio.ImageIO;

public class OBJ_Door extends SuperObject {

    @SuppressWarnings("CallToPrintStackTrace")
    public OBJ_Door() {
        name = "Door";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/res/objects/Enclosed_Entrance.png"));
        } catch (IOException e) {
            e.printStackTrace(); 
        }
        collision = true;
    }
}
