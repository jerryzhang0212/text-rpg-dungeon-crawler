import java.util.Scanner;

//A Dungeon Crawler is a Text RPG
//Goal is Survive 5 rooms and defeat any monsters you meet

public class MyProgram
{
    private static final Scanner SC = new Scanner(System.in);

    // Those are game variables (should be private fields)
    private static int playerHP;
    private static int playerMaxHP;
    private static int roomsCleared;

    // constants (final and static should be initialized when declared)
    private static final int TOTAL_ROOMS = 5;
    private static final int START_HP = 20;
    private static final int MIN_MON_HP = 10;
    private static final int MAX_MON_HP = 16;
    private static final int MIN_ATK = 3;
    private static final int MAX_ATK = 6;
    private static final int MIN_MON_ATK = 2;
    private static final int MAX_MON_ATK = 8;
    private static final int MIN_HEAL = 4;
    private static final int MAX_HEAL = 5;

    public static void main(String[] args)
    {
        while(true)
        {
            printTitle();
            runGame();
            System.out.println();
            System.out.print("Play again? R to continue:");
            String again = SC.nextLine();
            if (!again.equals("R"))
            {
                System.out.println("Thank you for playing!");
                return;
            }
        }
    }

    //main game loop
    private static void runGame()
    {
        //Set the player's starting max HP and current HP
        playerMaxHP = START_HP;
        playerHP = START_HP;

        roomsCleared = 0;

        System.out.println("You enter the Dungeon with " + playerHP + " HP");
        System.out.println("Survive " + TOTAL_ROOMS + " rooms to win...");
        int roomNumber = 1;
        while(roomNumber <= TOTAL_ROOMS && playerHP > 0)
        {
            System.out.println("Room " + roomNumber);
            runRoom(roomNumber);

            if (playerHP > 0)
            {
                roomsCleared++;
                System.out.println("Current HP:" + playerHP + "/" + playerMaxHP);
                System.out.println();
            }
            //Move to the next room
            roomNumber++;
        }

        if (playerHP > 0 && roomsCleared >= TOTAL_ROOMS)
        {
            System.out.println("You cleared all " + TOTAL_ROOMS + " rooms!");
            System.out.println("You win!");
        }
        else if (playerHP <= 0)
        {
            System.out.println("You are DEAD in the Dungeon. Game over.");
        }
        else
        {
            System.out.println("You left the Dungeon early.");
        }
    }

    //what happens in each room
    private static void runRoom(int roomNumber)
    {
        int eventRoll;

        //Room 1 must always be a monster
        if (roomNumber == 1)
        {
            eventRoll = 1;
        }
        else
        {
            //Monster 50%, Potion 25%, Empty 25%
            double roll = Math.random();
            if (roll < 0.5)
            {
                eventRoll = 1;//monster
            }
            else if (roll < 0.75)
            {
                eventRoll = 2;//potion
            }
            else
            {
                eventRoll = 3;//empty
            }
        }

        //Handle the event
        if (eventRoll == 1)
        {
            System.out.println("A " + getMonsterName() + " appears!!!!!");
            boolean survived = fightMonster();
            if (!survived)
            {
                return;
            }
        }
        else if (eventRoll == 2)
        {
            System.out.println("You found a healing potion!");
            int heal = (int)(Math.random() * (MAX_HEAL - MIN_HEAL + 1)) + MIN_HEAL;

            playerHP += heal;
            if (playerHP > playerMaxHP)
            {
                playerHP = playerMaxHP;
            }

            System.out.println("You drink it and restore " + heal + " HP");
        }
        else
        {
            System.out.println("This room is empty. You move on carefully.");
        }
    }

    //fight logic
    private static boolean fightMonster()
    {
        //Set a random starting HP for the monster
        int monsterHP = (int)(Math.random() * (MAX_MON_HP - MIN_MON_HP + 1)) + MIN_MON_HP;

        while (playerHP > 0 && monsterHP > 0)
        {
            System.out.println("Your HP:" + playerHP + "/" + playerMaxHP + " Monster HP:" + monsterHP);
            System.out.println("Choose your action:");
            System.out.println("1:Attack   2:Defend   3:Heal");
            System.out.println("Enter 1 / 2 / 3 (or anything else to hesitate):");

            String choice = SC.nextLine();
            System.out.println();

            //Monster decides if it will defend this turn, and 50% chance to defend
            boolean monsterDefends = (Math.random() < 0.5);

            //ATTACK
            if(choice.equals("1"))
            {
                int dmg = (int)(Math.random() * (MAX_ATK - MIN_ATK + 1)) + MIN_ATK;
                //Monster Defends part of the attack
                if (monsterDefends)
                {
                    int reduced = dmg / 2;
                    if (reduced < 1)
                    {
                        reduced = 1;
                    }
                    monsterHP -= reduced;
                    System.out.println("You attack! Monster defends and only takes " + reduced + " damage");
                }
                else
                {
                    monsterHP -= dmg;
                    System.out.println("You attack for " + dmg + " damage.");
                }
            }
            //DEFEND
            else if (choice.equals("2"))
            {
                if (monsterDefends)
                {
                    System.out.println("Both you and the monster are defending! A tense standoff...");
                }
                else
                {
                    System.out.println("You take a defensive stance.");
                }
            }
            //HEAL
            else if (choice.equals("3"))
            {
                int heal = (int)(Math.random() * (MAX_HEAL - MIN_HEAL + 1)) + MIN_HEAL;
                int before = playerHP;
                playerHP = playerHP + heal;
                if (playerHP > playerMaxHP)
                {
                    playerHP = playerMaxHP;
                }
                System.out.println("You heal " + (playerHP - before) + " HP.");
            }
            //Player enters anything else
            else
            {
                System.out.println("You stop and do nothing this round...");
                System.out.println("The monster looks confused, then attacks you cautiously!");
                playerHP = playerHP - 3;
                System.out.println("You lost 3 HP from the monster's test attack!");
            }

            //Monster's turn
            if (monsterHP > 0)
            {
                //If monster defends
                if (monsterDefends)
                {
                    //Only print this if the player did NOT defend
                    if (!choice.equals("2"))
                    {
                        System.out.println("The monster defends this round");
                    }
                }
                else
                {
                    int monDmg = (int)(Math.random() * (MAX_MON_ATK - MIN_MON_ATK + 1)) + MIN_MON_ATK;

                    if (choice.equals("2"))
                    {
                        monDmg = monDmg / 2;
                        if (monDmg < 1)
                        {
                            monDmg = 1;
                        }
                        System.out.println("You raise your guard! The monster's attack is weaker");
                    }

                    playerHP -= monDmg;
                    System.out.println("Monster attacks you for " + monDmg + " damage.");
                }
            }
        }

        //Fight ends
        if (playerHP <= 0)
        {
            return false;//Player died
        }
        else
        {
            System.out.println("You defeated the monster!");
            //Give a small HP reward
            int reward = (int)(Math.random() * 3) + 1;
            playerHP = playerHP + reward;
            if (playerHP > playerMaxHP)
            {
                playerHP = playerMaxHP;
            }
            System.out.println("You recover " + reward + " HP.");
            //Player survived
            return true;
        }
    }

    private static String getMonsterName()
    {
        int roll = (int)(Math.random() * 6) + 1; // 1–6

        if (roll == 1) return "Goblin";
        if (roll == 2) return "Skeleton";
        if (roll == 3) return "Orc";
        if (roll == 4) return "Zombie";
        if (roll == 5) return "Bat";
        return "Slime"; // roll == 6
    }

    //Shows the intro text when the game starts
    private static void printTitle()
    {
        System.out.println("A Dungeon Crawler");
        System.out.println("Survive 5 rooms. Attack, defend, or heal in battles.");
        System.out.println("Each room has random events. Good luck!");
        System.out.println();
    }
}