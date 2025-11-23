package mid_.devices;
import java.util.Scanner;
public class input {
    output outputD= new output();
    private Scanner scanner= new Scanner(System.in);

    public String readInput_line()
    {
        return scanner.nextLine();
    }
    
    public int readInt()
    {
        while (true) {
            if (scanner.hasNextInt())
            {
               return scanner.nextInt();
            }
            else
            {
                outputD.display("Input an integer please"); 
                scanner.next();
            }
            
        }
    }

}
