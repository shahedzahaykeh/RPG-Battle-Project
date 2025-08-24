package rpgbattle.model;

import java.util.Random;

public interface WeaponInterface {
    static final Random rand = new Random();


    public String getDescription();
    public String attack(GameCharacter attacker, GameCharacter target);
    
}