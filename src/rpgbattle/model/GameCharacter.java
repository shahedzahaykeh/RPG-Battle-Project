package rpgbattle.model;

import java.util.Random;

public class GameCharacter {
    protected static final Random rand = new Random();

    protected String name;
    protected int hitPoints;
    protected int energy;
    protected WeaponInterface weapon;  

    public GameCharacter(String name, int hitPoints, int energy, WeaponInterface weapon) {
        this.name = name;
        this.hitPoints = hitPoints;
        this.energy = energy;
        this.weapon = weapon; 
    }

    public String getWeaponDescription() {
        return weapon. getDescription();
    }

    public String attack(GameCharacter target) {
        return weapon.attack(this, target);
    }

    public String getName() {
        return name;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getEnergy() {
        return energy;
    }

    public void takeDamage(int damage) {
        hitPoints = Math.max(0, hitPoints - damage);
    }

    public boolean useEnergy(int amount) {
        if (energy >= amount) {
            energy -= amount;
            return true;
        } else {
            return false;
        }
    }

    public void recover() {
        if (isAlive()) {
            energy++;
            hitPoints++;
        }
    }

    public boolean isAlive() {
        return hitPoints > 0;
    }
}
