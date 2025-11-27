//Dawson Prewett
public class Jelly {

	private String name;
    private int calories;
    private String fruitType;

   
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
       
        if (calories >= 50 && calories <= 200) {
            this.calories = calories;
        }
    }

    public String getFruitType() {
        return fruitType;
    }

    public void setFruitType(String fruitType) {
        
        if (fruitType.equalsIgnoreCase("apple") || fruitType.equalsIgnoreCase("blueberry")
                || fruitType.equalsIgnoreCase("grape") || fruitType.equalsIgnoreCase("strawberry")
                || fruitType.equalsIgnoreCase("tomato")) {
            this.fruitType = fruitType;
        }
    }
    
    public boolean equals(Jelly object) { //Checks to see if the characteristics of the jelly match each other.
        if (this == object)
            return true;
        if (object == null)
            return false;
        if (getClass() != object.getClass())
            return false;
        Jelly other = object;
        if (calories != other.calories)
            return false;
        if (fruitType == null) {
            if (other.fruitType != null)
                return false;
        } else if (!fruitType.equalsIgnoreCase(other.fruitType))
            return false;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equalsIgnoreCase(other.name))
            return false;
        return true;
    }
    
    
    
    
    
    
    
    
    public String toString() {
        return "Jelly\nName: " + name + "\nCalories: " + calories + "\nFruit Type: " + fruitType + "\n";
    }
	
	
	
}
