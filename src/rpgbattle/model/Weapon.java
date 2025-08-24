// package rpgbattle.model;

// /**
//  * Weapon
//  */
// public interface Weapon {

//     String getWeaponDescription();
//     String attack();
// }

package rpgbattle.model;

import java.util.Random;

/**
 * Weapon
 */
public class Weapon {
    protected static final Random rand = new Random();
    private final int swordMinDamage;
    private final int swordMaxDamage;
    private final int fireballDamage;
    private final int fireballEnergyRequired;

 

    public Weapon(int swordMinDamage, int swordMaxDamage, int fireballDamage, int fireballEnergyRequired) {
        this.swordMinDamage = swordMinDamage;
        this.swordMaxDamage = swordMaxDamage;
        this.fireballDamage = fireballDamage;
        this.fireballEnergyRequired = fireballEnergyRequired;
    }


    public String getDescription(){
        if (fireballDamage > 0) {
            return "Fireball (" + fireballEnergyRequired + " ⚡️ → " + fireballDamage + " ☠️)";
        } else {
            if (swordMinDamage == swordMaxDamage ) {
                return "Sword (" + swordMinDamage + " ☠️)";
            } else {
                return "Sword (" + swordMinDamage + "–" + swordMaxDamage + " ☠️)";
            }
        }
 
        
    }

    public String makeAttack(GameCharacter attacker, GameCharacter target){
        if (fireballDamage > 0) {
            if (attacker.useEnergy(fireballEnergyRequired)) {
                target.takeDamage(fireballDamage);
                return attacker.getName() + " hit " + target.getName() + " with a fireball for "
                    + fireballDamage + " points of damage";
            } else {
                return attacker.getName() + " did not have enough energy for a fireball attack";
            }
        } else {
            int damage = rand.nextInt(swordMaxDamage - swordMinDamage + 1) + swordMinDamage;
            target.takeDamage(damage);
            return attacker.getName() + " struck " + target.getName() + " with a sword for "
                + damage + " points of damage";
        }
    }





}
