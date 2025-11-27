//Dawson Prewett
public class Fruit implements Comparable<Fruit>
{
	 private String type;
	 private double weight;
	 private static final String[] fruits = {"Apple", "Orange", "Banana", "Kiwi", "Tomato"};
	 
	 public Fruit() //Default value of fruit.
	 {
	        this.type = "Apple";
	        this.weight = 1.0;
	    }
	 	 
	 
	 public String getType() 
	 {
	        return type;
	    }
	 
	 
	 public double getWeight() 
	 {
	        return weight;
	    }
	 
	 
	 
	 public void setType(String type) 
	 {
	        if (isvalidfruit(type)) {
	            this.type = type.toLowerCase();
	        }
	    }
	 
	 
	 
	 
	 public void setWeight(double weight) 
	 {
	        if (weight > 0) 
	        {
	            this.weight = weight;
	        }
	        else 
	        	return;
	 }
	 
	 
	 
	 
	 public Fruit(String type, double weight) //Fruit Constructor
	 {
	        if (isvalidfruit(type)) {
	            this.type = type;
	        } else {
	            this.type = "apple";
	        }
	        this.weight = (weight > 0) ? weight : 1.0;
	    }
	
	 
	 private boolean isvalidfruit(String type) //Checks to see if the Fruit listed is valid.
	 {
	        if (type == null) 
	        {
	            return false;
	        }
	        for (String validType : fruits) {
	            if (validType.equalsIgnoreCase(type.trim()))
	            {
	                return true;
	            }
	        }
	        return false;
	    }
	 
	 
	 public int compareTo(Fruit other)  //compares fruits to return specific type.
	 {
	        if (other == null) 
	        {
	            return -1;
	        }
	        if (this.weight != other.weight) 
	        {
	            return Double.compare(this.weight, other.weight);
	        }
	        return this.type.compareTo(other.type);
	    }
	 
	 
	
	
	public String toString() 
	{
	        return  type + " " + weight;
	    }
	
	
	
}
