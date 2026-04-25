
public class FatGuy
{
    public static int pts;
    public FatGuy(int a){
        pts = a;
    }
    
    public int getFatPts(){
        return pts;
    }
    public void SubtractFat(int a){
        pts -= a;
    }
    public void AddFat(int a){
        pts += a;
    }
    public void ml(){
    Thread thread = new Thread(() -> {
        for (int i = 0; i < 10000; i++) {
            try {
                Thread.sleep(1000);
            } catch (Exception e ) {
                throw new RuntimeException(e);
            }
            if(Upgrades.level == 0){
                pts++;
            }
            if(Upgrades.level == 2){
                pts--;
            }


            
            
        }
    });
    thread.start();
}
    
}
