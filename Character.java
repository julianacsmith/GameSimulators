import java.util.*;

public class Character{
    private String name;
    private int district;
    private int weapon;
    private int strength;
    private int weakness;

    // Constructors depending on complexity lvl (determined in interface)

    public Character(String n, int d){
        this.name = n;
        this.district = d;
        this.weapon = -1;
        this.strength = -1;
        this.weakness = -1;
    }

    public Character(String n, int d, int w){
        this.name = n;
        this.district = d;
        this.weapon = w;
        this.strength = -1;
        this.weakness = -1;
    }

    public Character(String n, int d, int w, int s, int w2){
        this.name = n;
        this.district = d;
        this.weapon = w;
        this.strength = s;
        this.weakness = w2;
    }

    // Accessors 

    public String getName(){
        return this.name;
    }

    public int getDistrict(){
        return this.district;
    }

    public int getWeapon(){
        return this.weapon;
    }

    public int getStrength(){
        return this.strength;
    }

    public int getWeakness(){
        return this.weakness;
    }

    // Modifiers

    public void setName(String n){
        this.name = n;
    } 

    public void setDistrict(int d){
        this.district = d;
    }

    public void setWeapon(int w){
        this.weapon = w;
    }

    public void setStrength(int s){
        this.strength = s;
    }

    public void setWeakness(int w){
        this.weakness = w;
    }
}