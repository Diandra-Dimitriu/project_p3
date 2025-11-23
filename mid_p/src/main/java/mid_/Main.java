package mid_;


import mid_.battle.battle;
import mid_.battle.character;

public class Main {
    public static void main(String[] args)
    {
    
        character chara= new character();
        battle battleD= new battle();
        battleD.fight_guardian(chara);

    }

}
