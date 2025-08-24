package rpgbattle.model;

public class Fireball implements WeaponInterface {
    public  int fireballDamage;
    public  int fireballEnergyRequired;


    public Fireball(int fireballDamage, int fireballEnergyRequired){
        this.fireballDamage = fireballDamage;
        this.fireballEnergyRequired = fireballEnergyRequired;
       
    }
    

    public String getDescription(){

    return "Fireball (" + fireballEnergyRequired + " ⚡️ → " + fireballDamage + " ☠️)";

    }

    public String attack(GameCharacter attacker, GameCharacter target){

        if (attacker.useEnergy(fireballEnergyRequired)) {
                target.takeDamage(fireballDamage);
                
                return attacker.getName() + " hit " + target.getName() + " with a fireball for "
                    + fireballDamage + " points of damage";

            } else {
                return attacker.getName() + " did not have enough energy for a fireball attack";

    }
    
}
}