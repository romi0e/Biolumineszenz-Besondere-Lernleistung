import java.awt.image.*;
import javax.imageio.*;
import java.io.*;

public class eval {
    public static void main(String[] args) {

        if (args == null || args.length == 0) {
            System.err.println("no passed filepath");
            return;
        }

        String filepath = args[0];
        File file = new File(filepath);
        BufferedImage img = null;

        try { img = ImageIO.read(file);}
        catch (IOException e) {e.printStackTrace(System.out); }

        // Als Array
        int[][] bild = new int[img.getWidth()][img.getHeight()];

        for (int i=0; i<img.getWidth();i++){
            for(int j=0; j<img.getHeight();j++){
                bild[i][j]= img.getRGB(i,j);
            }
        }

        float maxBrightness = 0; 

        // Brightness + direkt vergleich : 
        for (int i=0; i<img.getWidth();i++){
            for(int j=0; j<img.getHeight();j++){
            int colour = bild[i][j];

            // Farbkomponente extrahieren (?): 
            int red = (colour >>> 16) & 0xFF;
            int green = (colour >>> 8) & 0xFF;
            int blue = (colour >>> 0) & 0xFF;

            // Helligkeit berechnen
            float brightness = (red * 0.2126f + green * 0.7152f + blue * 0.0722f) / 255 ;

            maxBrightness = Math.max(brightness, maxBrightness);
            }
        }
    System.out.println("Hellster Pixel im Bild:  " + maxBrightness );
    }
}
