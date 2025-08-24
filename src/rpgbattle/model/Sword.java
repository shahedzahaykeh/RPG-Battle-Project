package rpgbattle.model;

public class Sword implements WeaponInterface {
    private final int swordMinDamage;
    private final int swordMaxDamage;


    public Sword(int swordMinDamage, int swordMaxDamage){     //, GameCharacter attacker, GameCharacter target){
        this.swordMaxDamage = swordMaxDamage;
        this.swordMinDamage = swordMinDamage;
        
    }
    
    
    public String getDescription(){

        if (swordMinDamage == swordMaxDamage ) {
            return "Sword (" + swordMinDamage + " ☠️)";
        } else {
            return "Sword (" + swordMinDamage + "–" + swordMaxDamage + " ☠️)";
        }
    }
    
    
    public String attack(GameCharacter attacker, GameCharacter target){
        int damage = rand.nextInt(swordMaxDamage - swordMinDamage + 1) + swordMinDamage;
            target.takeDamage(damage);
            return attacker.getName() + " struck " + target.getName() + " with a sword for "
                + damage + " points of damage";
    }
}

