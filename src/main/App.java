package main;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
}
/*
optional game loop:
double drawInterval = 1000000000/FPS;
double delta = 0;
long lastTime = System.nanoTime();
long currentTime;

while(gameThread != null) {

    currentTime = System.nanoTime();
delta += (currentTime - lastTime) / drawInterval;

lastTime = currentTime;

if(delta >= 1) {
update();
repaint();

delta--;
}

}

}


    
*/

/*
another gameloop currently used

double drawInterval = 1000000000/FPS; // 0.01666 drawing screen reaction
        double nextDrawTime = System.nanoTime() + drawInterval; // start of gameloop animation loop
        while(gameThread != null) {
            
            long currentTime = System.nanoTime(); // counts sources in nano seconds
            
            update();

            // updates and repaints
            repaint(); 

           
            
            try {
                 double remainingTime = nextDrawTime - System.nanoTime();
                 remainingTime = remainingTime/1000000;

                 if(remainingTime < 0) {
                    remainingTime = 0;
                 }
                Thread.sleep((long) remainingTime);

                nextDrawTime += drawInterval;
            } catch (InterruptedException e) {
               
                e.printStackTrace();
            }
        }
*/