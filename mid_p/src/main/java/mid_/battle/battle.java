package mid_.battle;
import mid_.devices.input;
import mid_.devices.output;
import mid_.enemies.Guardian;

import java.util.Map;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class battle {

    input inputD= new input();
    output outputD= new output();
    Guardian guard= new Guardian();
    randomy random= new randomy();

    public void fight_guardian(character chara)
    {
        Scanner sc = new Scanner(System.in);
        int can_heal=0;
        outputD.clearScreen();
        outputD.display("An enemy blocks your path.");
        outputD.display("He has the appearance of a human covered in tree barck.");
        outputD.display("He seems to be the tallest tree around these woods.");

        outputD.display("His name is "+guard.get_name()+".");
        outputD.display("");

        guard.display_dialogue(0);

        outputD.display("The fight begins!");
        int original=chara.get_health();
        Map <String, Integer> abilities_c=chara.get_abilities();
        Map <String, Integer> abilities_e=guard.get_abilities();
        List <String> enemy_abilities= new ArrayList<>(abilities_e.keySet());
        outputD.waitForEnter();
        outputD.clearScreen();
        while(guard.get_health()>0 && chara.get_health()>0)
        {
            chara.unequip_shield();

            outputD.display("It is your turn to strike!");
            outputD.display("Your health:"+chara.get_health());
            outputD.display("Pick an action:");
            outputD.display("1.Use ability\n2.Get information\n3.Use shield\n4.Heal");
            int a=inputD.readInt();
            outputD.clearScreen();

            switch(a){
                case 1:
                {

                    outputD.display("----- Abilities -----");
                    abilities_c.forEach((key, value)->
                    {
                        outputD.displayf("%-15s : %d%n",key,value);
                    });
                    outputD.display("-----------------");

                    outputD.display("Ability to use:");
                    String key=inputD.readInput_line();
                    while (!abilities_c.containsKey(key))
                    {
                        outputD.display("Ability not found try again!");
                        key=inputD.readInput_line();
                    }
                    int val=abilities_c.get(key);

                    outputD.display("The enemy took "+val+" damage!");
                    guard.damage(val);
                    outputD.display("Their health is now at: "+guard.get_health());
                    break;

                }

                case 2:
                {

                    outputD.display("The information known about your foe:");
                    guard.display_info();
                    break;

                }
                case 3:
                {

                    outputD.display("Shield equipped!");
                    outputD.display("Every hit taken is now only half as affective!");
                    chara.got_shield();

                    break;

                }
                case 4:
                {
                    if (can_heal==0)
                    {
                        can_heal=2;

                        outputD.display("Your health has been restored!");
                        chara.heal(original);
                        outputD.display("Your current health:"+chara.get_health());
                    }

                    else
                    {
                        outputD.display("You have used you heal too much!");
                        outputD.display("Wait another:"+(can_heal-1)+" to heal");
                    }
                }

            }
            if (can_heal!=0)
            {
                can_heal=can_heal-1;
            }
            outputD.waitForEnter();
            outputD.clearScreen();


            outputD.display("It is your enemies turn to strike!");
            int index=random.pick(0,abilities_e.size()-1);
            String randomAbility=enemy_abilities.get(index);
            int dmg=abilities_e.get(randomAbility);

            if (index%3==0)
            {
                int talk=random.pick(1,2);
                guard.display_dialogue(talk);
            }


            // mini game here shall be

            outputD.display("Your enemy uses "+randomAbility+" against you");
            outputD.waitForEnter();

            boolean passed = mini_game.playRhythmEvent(sc);

            if(!passed)
            {
                 if (chara.get_shield()==true)
                {
                     outputD.display("But your shield is equipped so you only take "+dmg/2+" damage!");
                     chara.damage(dmg/2);
                }
                else
                 {
                    outputD.display("You take "+dmg+" damage!");
                    chara.damage(dmg);
                }

            }
            else
            {
                outputD.display("You dodged the attack!");
            }
            
            outputD.display("Your health now is: "+chara.get_health());

            outputD.waitForEnter();
            outputD.clearScreen();
        }
        
        outputD.clearScreen();

        
    if (chara.get_health()==0)
    {
        outputD.display("You lost");
    }
    else 
    {
        outputD.display("You won!");
        chara.level_up(original);   
        outputD.display("You leveled up!");
        outputD.display("Your level now is "+chara.get_level()+" and your health is increased to " + chara.get_health());
    }
    }

}
