class Upgrades
{
    public static int level = 0;
    public static int pcl = 1;
    public static int dl = 0;

    public Upgrades(){
    }
    public void powerClick(){
        ClickableArea.score -= 50*pcl;
        ClickableArea.count++;
        pcl++;
    }
    public void goToGym(){
        ClickableArea.score -= 50;
        FatGuy.pts -= 50;
    }
    public void diet(){
        if (dl < 2){
        ClickableArea.score -= 100 + dl*100;
        level++;
        dl++;
        }
    }

}