import java.time.Clock;
import java.util.Scanner;
public class FinalProject 
{
    public static void main (String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Here are your instructions: \nA fatman will appear on your screen as well as a score and points.");
        System.out.println("Everytime you click on the fatman, the fatman will lose score and you will gain points! \nIf you stop clicking, the fatman will gain his weight back, one score every second");
        System.out.println("Your objective is to make the fatman have 0 points! \nThere will be upgrades that can help you.");
        System.out.println("These upgrades costs points. Each time you click, you will get one point.");
        System.out.println("There are three upgrades: \n\t1. Power Click (50 pts) \n\t2. Go to gym (50 pts) \n\t3. Diet (100 pts)");
        System.out.println("The Power Click makes it so that the fatman loses two score every click instead of one");
        System.out.println("The Go to gym upgrade makes him instantly lose 50 score \nThe Diet upgrade makes it so that he doesn't gain score anymore and will start to lose weight");
        System.out.println("Male (1) or Female (2)");
        ui.gender = scan.nextInt();
        System.out.println("Good Luck! Ready (Type 1 if Ready, Type 2 to Exit)?");
        int Ready = scan.nextInt();
        while(Ready != 1 && Ready != 2){
            System.out.println("Good Luck! Ready (Type 1 if Ready, Type 2 to Exit)?");
            Ready = scan.nextInt();
        }
        if(Ready == 1){
            FatGuy piggy = new FatGuy(1001); 
            piggy.ml();
            ui ui = new ui();
            ui.createUI(piggy);
        }
        if(Ready == 2){
            System.out.println("Have a good day!");
        }
    }
    
}    
