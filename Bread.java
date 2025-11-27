//Dawson Prewett
public class Bread {
	private String name;
    private int calories;
    private String type;

    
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
        if (calories >= 50 && calories <= 250)
            this.calories = calories;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type.equalsIgnoreCase("honey wheat") || type.equalsIgnoreCase("white")
                || type.equalsIgnoreCase("whole grain") || type.equalsIgnoreCase("whole wheat")) {
            this.type = type;
        }
    }

    public boolean equals(Bread object) { //Checks to see if the bread characteristics match each other.
        if (this == object)
            return true;
        if (object == null)
            return false;
        if (getClass() != object.getClass())
            return false;
        Bread other = object;
        if (calories != other.calories)
            return false;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equalsIgnoreCase(other.name))
            return false;
        if (type == null) {
            if (other.type != null)
                return false;
        } else if (!type.equalsIgnoreCase(other.type))
            return false;
        return true;
    }
    
    
    
    
    
    
    
    public String toString() {
        return "Bread\nName: " + name + "\nCalories: " + calories + "\nType: " + type + "\n";
    }
	
	
}
