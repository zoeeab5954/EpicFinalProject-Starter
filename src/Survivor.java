public class Survivor extends Character {
	
	public Survivor(String name, int power) {
		super(name, power);
	}
	
	@Override 
	public String getSummary() {
		return "Survivor: " + getName()
		+ " | Survival Power: " + getPower();
	}
}
