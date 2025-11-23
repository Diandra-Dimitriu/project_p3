package mid_.battle;
import java.util.HashMap;
import java.util.Map;

import mid_.devices.output;

public class character {
    // for start:
    protected int health=100;
    protected int level=1;
    protected Map <String, Integer> abilities= new HashMap<>();
    protected String[] dialogue=new String[3];
    protected boolean can_use_shield=false;
    protected String name="Russel";

    output outputD= new output();

    //name

    public String get_name(){
        return name;
    }
    public void display_dialogue(int a)
    {
        outputD.display(dialogue[a]);
    }

    //health

    public int get_health()
    {
        return health;
    }
        public void damage(int dmg)
    {
        health=health-dmg;
    }
        public void heal(int original)
    {
        health=health+original/3;
        if (health>original)
        {
            health=original;
        }
    }

    //level
    public void level_up(int original)
    {
        health=original+25;
        level=level+1;
    }
    public int get_level()
    {
        return level;
    }

    //abilities

    public Map <String, Integer> get_abilities(){
        return abilities;
    }
    public void add_ability(String ability, int damage){
        abilities.put(ability, damage);
    }

    //shield

    public boolean get_shield(){
        return can_use_shield;
    }
    public void got_shield(){
        can_use_shield=true;
    }
    public void unequip_shield()
    {
        can_use_shield=false;
    }
    
    //constructor
    public character() {
    abilities.put("Slash", 20);
}


}
