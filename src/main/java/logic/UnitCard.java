package logic;

public class UnitCard {
    private String name;
    private int bloodCost;
    private int power;
    private int health;
    private String flavorText;

    public UnitCard(String name, int bloodCost, int power, int health, String flavorText) {
        this.setName(name);
        this.setBloodCost(bloodCost);
        this.setPower(power);
        this.setHealth(health);
        this.setFlavorText(flavorText);
    }

    public void setName(String name) {
        if (name.isBlank()) {
            name = "Creature";
        }
        this.name = name;
    }
    public void setBloodCost(int x) {this.bloodCost = Math.max(x, 0);}
    public void setPower(int x) {this.power = Math.max(x, 0);}
    public void setHealth(int x) {this.health = Math.max(x, 1);}
    public void setFlavorText(String x) {this.flavorText = x;}

    public String getName() {
        return this.name;
    }
    public int getBloodCost() {
        return this.bloodCost;
    }
    public int getPower() {
        return this.power;
    }
    public int getHealth() {
        return this.health;
    }
    public String getFlavorText() {
        return this.flavorText;
    }

    public boolean equals(UnitCard other) {
        return this.name.equals(other.name);
    }


    public String toString() {
        return this.getName() + " (POW: " + this.getPower() + ", HP: " + this.getHealth() + ")";
    }
}
