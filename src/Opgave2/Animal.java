package Opgave2;

    abstract class Animal {

    private String name;
    private int energy;

    public Animal(String name, int energy) {
        this.name = name;
        this.energy = energy;
    }

    public String getName() {
        return name;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = Math.max(0, energy);
    }

    public boolean isActive() {
        return energy > 0;
    }

    public abstract int attack();

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " \"" + name + "\" (energi: " + energy + ")";
    }

}
