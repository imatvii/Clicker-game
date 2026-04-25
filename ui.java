import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ui extends JFrame {
    public static int gender;
    private double c; 
    public static String file = "./1.png";
    private BufferedImage fullImage;
    private BufferedImage croppedImage;
    Upgrades upgrade = new Upgrades();
    int[] fatnum = new int[]{1100, 1000, 800, 600, 400, 200, 0};
    public ui() {
        
    }
    public void createUI(FatGuy piggy){
      ui ui = new ui();
      ImageIcon imageIcon = new ImageIcon(ui.getCroppedImage(610,0,155,370)); //615,0,150,370
      JFrame frame = new JFrame();
      frame.setLayout(new FlowLayout());
      JLabel img = new JLabel();
      JLabel upgrade1 = new JLabel();
      JLabel upgrade2 = new JLabel();
      JLabel upgrade3 = new JLabel();
      JLabel label = new JLabel();
      JLabel label2 = new JLabel();
      JLabel label3 = new JLabel();
      this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      this.pack();
      this.setSize(1000, 1000);
      img.setIcon(imageIcon);
      imageIcon = new ImageIcon(ui.getCroppedImage(15,972,74,80));
      upgrade1.setIcon(imageIcon);
      imageIcon = new ImageIcon(ui.getCroppedImage(164,972,74,80));
      upgrade2.setIcon(imageIcon);
      imageIcon = new ImageIcon(ui.getCroppedImage(90,972,74,80));
      upgrade3.setIcon(imageIcon);
      label.setText("Points: " + FatGuy.pts);
      label2.setText("Score: " + ClickableArea.score);
      frame.getContentPane().setBackground(Color.WHITE);
      frame.add(img);
      frame.add(upgrade1);
      frame.add(upgrade2);
      frame.add(upgrade3);
      frame.add(label);
      frame.add(label2);
      frame.add(label3);
      frame.setSize(700, 450);
      frame.setVisible(true);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setLocationRelativeTo(null);
      img.addMouseListener(new MouseAdapter() {
        public void mouseClicked(MouseEvent me) {
          piggy.SubtractFat(ClickableArea.count);
          ClickableArea.score++;
          c++;
        }
      });
      upgrade1.addMouseListener(new MouseAdapter() {
        public void mouseClicked(MouseEvent me) {
          if(ClickableArea.score >= Upgrades.pcl*50){
            upgrade.powerClick();
          }
        }
      });
      upgrade2.addMouseListener(new MouseAdapter() {
        public void mouseClicked(MouseEvent me) {
          if(ClickableArea.score >= 50){
            upgrade.goToGym();
          }
        }
      });
      upgrade3.addMouseListener(new MouseAdapter() {
        public void mouseClicked(MouseEvent me) {
          if (Upgrades.dl == 2){

          }
          else if(ClickableArea.score >= 100 + 100*Upgrades.dl){
            upgrade.diet();
          }
        }
      });
        ImageIcon icon = new ImageIcon();
        while(FatGuy.pts >= 0 && FatGuy.pts < 1100){
          if(gender == 1){
            if(FatGuy.pts <= fatnum[0] && FatGuy.pts > fatnum[1]){
              icon = new ImageIcon(ui.getCroppedImage(775,0,300,370));
              img.setIcon(icon);
            }
            if(FatGuy.pts <= fatnum[1] && FatGuy.pts > fatnum[2]){
              icon = new ImageIcon(ui.getCroppedImage(610,0,150,370));
              img.setIcon(icon);
            }
            if(FatGuy.pts <= fatnum[2] && FatGuy.pts > fatnum[3]){
              icon = new ImageIcon(ui.getCroppedImage(465,0,150,370));
              img.setIcon(icon);
            }
            if(FatGuy.pts <= fatnum[3] && FatGuy.pts > fatnum[4]){
              icon = new ImageIcon(ui.getCroppedImage(305,0,150,370));
              img.setIcon(icon);
            }
            if(FatGuy.pts <= fatnum[4] && FatGuy.pts > fatnum[5]){
              icon = new ImageIcon(ui.getCroppedImage(160,0,150,370));
              img.setIcon(icon);
            }
            if(FatGuy.pts <= fatnum[5] && FatGuy.pts > fatnum[6]){
              icon = new ImageIcon(ui.getCroppedImage(10,0,150,370));
              img.setIcon(icon);
            }
        }
        if(gender == 2){
          if(FatGuy.pts <= fatnum[0] && FatGuy.pts > fatnum[1]){
            icon = new ImageIcon(ui.getCroppedImage(775,400,300,370));
            img.setIcon(icon);
          }
          if(FatGuy.pts <= fatnum[1] && FatGuy.pts > fatnum[2]){
            icon = new ImageIcon(ui.getCroppedImage(600,400,150,370));
            img.setIcon(icon);
          }
          if(FatGuy.pts <= fatnum[2] && FatGuy.pts > fatnum[3]){
            icon = new ImageIcon(ui.getCroppedImage(445,400,135,370));
            img.setIcon(icon);
          }
          if(FatGuy.pts <= fatnum[3] && FatGuy.pts > fatnum[4]){
            icon = new ImageIcon(ui.getCroppedImage(295,400,135,370));
            img.setIcon(icon);
          }
          if(FatGuy.pts <= fatnum[4] && FatGuy.pts > fatnum[5]){
            icon = new ImageIcon(ui.getCroppedImage(160,400,135,370));
            img.setIcon(icon);
          }
          if(FatGuy.pts <= fatnum[5] && FatGuy.pts > fatnum[6]){
            icon = new ImageIcon(ui.getCroppedImage(10,400,135,370));
            img.setIcon(icon);
          }
      }

          label.setText("Points: " + FatGuy.pts);
          label2.setText("Score: " + ClickableArea.score);
        }
        if(FatGuy.pts <= fatnum[6]){
          label.setText("YOU WIN!");
          label2.setText("Calories Burned: " + ui.cBurned(c));
          icon = new ImageIcon(ui.getCroppedImage(605,820,210,200));
          img.setIcon(icon);
          Upgrades.level = 0;
        }
        if(FatGuy.pts >= fatnum[0]){
          label.setText("YOU EXPLODED!");
          label2.setText("Calories Burned: " + ui.cBurned(c));
          icon = new ImageIcon(ui.getCroppedImage(820,800,250,220));
          img.setIcon(icon);
          Upgrades.level = 0;
        }
    }
    public BufferedImage getCroppedImage(int x, int y, int width, int height){
      try{
        fullImage = ImageIO.read(new File(file));
        croppedImage = fullImage.getSubimage(x, y, width, height);
      }
      catch (IOException e){
        e.printStackTrace();
      }
      return croppedImage;
    }
    public double cBurned(double a){
      return(a*0.002);
    }

    /*public static void main(String[] args) {
        System.out.println(file);
        FatGuy piggy = new FatGuy(1000);
        ui ui = new ui();
        ui.createUI(piggy);
    }*/
}
//genders
//cost
//calories burned