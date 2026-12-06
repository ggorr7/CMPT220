public class main {
    public static void main(String[] args) {

        //create a generic enemy and call its functions
        Enemy e1 = new Enemy(100, 10); 
        e1.attack(); 

        //create a fire and an ice wizard and call all functions
        Wizard w1 = new Wizard(300, 50, "ice"); 
        w1.attack(); 
        w1.damageType();
        Wizard w2 = new Wizard(200, 25, "fire"); 
        w2.attack(); 
        w2.damageType();

        //create a goblin and call its functions
        Goblin g1 = new Goblin(50, 10); 
        g1.attack();

    }
}
