package code;
import java.util.Date;

public class Creature {

    private static final int MIN_HEALTH = 1;
    private static final int MAX_HEALTH = 100;

    private String name;
    private Date dateOfBirth;
    private int health;
}
public Creature(String name, Date dateOfBirth, int health) {
    if (name == null || name.isEmpty()) {
        throw new IllegalArgumentException("Name must not be null or empty");
    }
    if (dateOfBirth == null || dateOfBirth.after(new Date())) {
        throw new IllegalArgumentException("Date cannot be null or in the future");
    }
    if (health < 1 || health > 100) {
        throw new IllegalArgumentException("Health must be between 1 and 100");
    }
    this.name = name;
    this.dateOfBirth = dateOfBirth;
    this.health = health;
}
public boolean isAlive() {
    if (health > 1) {
        return true;
    }
    return false;
}
 public void takeDamage(int damage) {
    if (damage < 0) {
        throw new IllegalArgumentException("Damage cannot be negative");
    }
    health -= damage;
    if (health < 0) {
        health = 0;
    }
 }

 public void heal(int healAmount) {
     if (health < 0) {
        throw new IllegalArgumentException("Health cannot be negative");
    }
    health += healAmount;
    if (health > MAX_HEALTH) {
        health = MAX_HEALTH;
    }
 }

public int getAgeYears() {
}



 public String getName() {
    return name;
 }
 public Date getDateOfBirth() {
    return dateOfBirth;
 }
 public int getHealth() {
    return health;
 }
