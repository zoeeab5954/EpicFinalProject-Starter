public class IslandExplorer extends Character {
	public IslandExplorer(String name, int power) {
		super(name, power);
	}
	
	@Override
	public String getSummary() {
		return "Island Explorer: " + getName()
		+ " | Exploration Power: " + getPower();
	}
}