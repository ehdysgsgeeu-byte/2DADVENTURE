package object;

import java.io.IOException;
import javax.imageio.ImageIO;

public class OBJ_Key extends SuperObject {

    @SuppressWarnings("CallToPrintStackTrace")
    public OBJ_Key() {
        name = "Key";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/res/objects/Key.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
