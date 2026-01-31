import java.util.Scanner;

class voldemortsRevenge{
    public static void main (String[] args){

        player hero = new player();

        String command = "";
        int room = 1;
        boolean hasAskedDubledore = false;
        String[] enemies = {"Death Eater","Dementor", "Werewolf","Acromantula"};

        Room[] world = new Room[5];
        world[1] = new Room("You are in Dumbledore's office.\nDumbledore looks worried. There is a magic mirror in the west corner.");
        world[2] = new Room("You are on a path. To the north is the forbidden forest. To the east, voldemort's castle, and to the south, a river. Some creatures are also there far away looking at you. Will you fight them?");
        world[3] = new Room("You are at the entrance to voldemort's castle. There is a path to the west.");
        
        world[1].setExits(0, 0, 0, 0);
        world[2].setExits(0, 3, 0, 0);
        world[3].setExits(0, 0, 0, 2);
    
        Scanner sc = new Scanner (System.in);
        
        while(true){
            // print room information;
            System.out.println(world[room].description);

            // status print
            hero.printStatus();

            //get player command
            System.out.print("> ");
            command = sc.nextLine();
            
            // deal with generic player movement
            if(command.equals("n")){
                if(world[room].n>0) room = world[room].n;
                else System.out.println("You can't go that way.");
            }

            else if(command.equals("s")){
                if(world[room].s>0) room = world[room].s;
                else System.out.println("You can't go that way.");
            }

            else if(command.equals("e")){
                if(world[room].e>0) room = world[room].e;
                else System.out.println("You can't go that way.");
            }

            else if(command.equals("w")){
                if(world[room].w>0) room = world[room].w;
                else System.out.println("You can't go that way.");
            }
            
            // deal with player special input
            else if(room==1){
                if(command.equals("ask dumbledore")){
                    System.out.println("Hermione and Ron have been kidnapped by lord voldemort");
                    System.out.println("you need to rescue them. Here is a magic amulet it will glow when you get close");
                    System.out.println("When you find them, say 'returnus'");
                    hero.takeAmulet();
                }
                else if(command.equals("exa mirror") || command.equals("exa magic mirror")) System.out.println("The mirror is large and has ancient writing . It says 'To useth this myrror, sayeth thou tralfaz' ");
                
                else if(command.equals("say tralfaz")){
                    System.out.println("you float up and through the mirror...");
                    room = 2;
                }
                else System.out.println("Sorry, I don't know how to do that.");
            }
            else if(room==2){

                if(command.equals("fight")){
                    int i = (int)(Math.random()*enemies.length);
                    System.out.println("A wild "+enemies[i]+" appeared to fight you!");
                }
            }
        }
    }
}

class player{

    private int score = 0;
    private boolean hasAmulet = false;

    public void takeAmulet(){
        hasAmulet = true;
        score += 10;
        System.out.println("You picked up the shiny Amulet!");
    }

    public void printStatus(){
        System.out.print("You have: ");
            if(hasAmulet){
                System.out.print("amulet ");
            }
            System.out.println();
            System.out.println("Score: "+score);
    }
}

class Room{

    String description;
    public Room (String d){
        this.description = d;
        this.n = 0; this.s = 0; this.e = 0; this.w = 0;
    }

    int n=0,s=0,e=0,w=0;
    public void setExits(int north,int east, int south, int west){
        this.n = north;
        this.s = south;
        this.e = east;
        this.w = west;
    }
}