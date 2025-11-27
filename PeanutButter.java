//Dawson Prewett
public class PeanutButter {

	  private String name;
	    private int calories;
	    private boolean isCrunchy;

	 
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
	        if (calories >= 100 && calories <= 300) {
	            this.calories = calories;
	        }
	    }

	    
	    public boolean isCrunchy() {
	        return isCrunchy;
	    }

	    public void setCrunchy(boolean isCrunchy) {
	        this.isCrunchy = isCrunchy;
	    }
	
	    
	    
	    public boolean equals(PeanutButter object) { //Checks to see if the peanut butter characteristics match each other. 
	        if (this == object)
	            return true;
	        if (object == null)
	            return false;
	        if (getClass() != object.getClass())
	            return false;
	        PeanutButter other = object;
	        if (calories != other.calories)
	            return false;
	        if (isCrunchy != other.isCrunchy)
	            return false;
	        if (name == null) {
	            if (other.name != null)
	                return false;
	        } else if (!name.equalsIgnoreCase(other.name))
	            return false;
	        return true;
	    }
	    
	   
	    
	    public String toString() {
	        return "PeanutButter\nName: " + name + "\nCalories: " + calories + "\nIs Crunchy:" + isCrunchy + "\n";
	    }
	    
	    
	
}
