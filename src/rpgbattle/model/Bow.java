package rpgbattle.model;

public class Bow implements WeaponInterface {
    int numberOfArrows;
    int arrowDamage;

    public Bow(int numberOfArrows, int arrowDamage){
        this.numberOfArrows = numberOfArrows;
        this.arrowDamage = arrowDamage;
    }


    public String getDescription(){

        return "Bow (" + numberOfArrows + " ⚡️ → " + arrowDamage + " ☠️)";
    
    }

    public String attack(GameCharacter attacker, GameCharacter target){

        if (numberOfArrows > 0) {
                target.takeDamage(arrowDamage);
                numberOfArrows--;
                return attacker.getName() + " hit " + target.getName() + " with an arrow for "
                    + arrowDamage + " points of damage";
            } else {
                return attacker.getName() + " did not have enough arrows to make a shot";
    }
    

    

    
    
}


}
