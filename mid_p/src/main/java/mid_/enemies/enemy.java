package mid_.enemies;
import java.util.HashMap;
import java.util.Map;

import mid_.devices.output;

public abstract class enemy {
    protected int health=0;
    protected Map <String, Integer> abilities= new HashMap<>();
    protected String[] info=new String[4];
    protected String[] dialogue=new String[3];
    protected boolean can_use_shield=false;
    protected String name;
    abstract void set();

    output outputD= new output();
    
    public String get_name(){
        return name;
    }
    public void display_info(){
        int i;
        for (i=0;i<info.length;i++)
        {
            outputD.display(info[i]);
        }
    }
    public void display_dialogue(int a)
    {
        outputD.display(dialogue[a]);
    }
    public int get_health()
    {
        return health;
    }
    public void damage(int dmg)
    {
        health=health-dmg;
    }
    public Map <String, Integer> get_abilities(){
        return abilities;
    }
    public boolean get_shield(){
        return can_use_shield;
    }
}
