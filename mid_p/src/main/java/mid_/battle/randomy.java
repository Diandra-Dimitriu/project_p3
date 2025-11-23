package mid_.battle;
import java.util.Random;
public class randomy {
    private Random rand;

    public randomy(){
        rand=new Random();
    }

    public int pick(int min, int max){
        return rand.nextInt((max-min)+1)+min;
    }

}
