public class Wizard extends Enemy{
    String type;
    public Wizard(int h, int d, String t) {
        super(h, d);
        type = t;
    }
    void damageType(){
        //if the type of wizard is 'fire', then print "this wizard shoots a fireball"
        //if the type is 'ice', then print "this wizard shoots an iceball"
        if (this.type.equalsIgnoreCase("fire") ){
            System.out.println("this wizard shoots a fireball");
        } else if(this.type.equalsIgnoreCase("ice") ) {
            System.out.println("this wizard shoots an iceball");
        } else{
            System.out.println("The " + this.type + " wizard is wizarding"); 
        }

    }
}
