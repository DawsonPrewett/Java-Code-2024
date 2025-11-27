//Dawson Prewett
public class PBJSandwich {

	private Bread topSlice;
    private PeanutButter peanutButter;
    private Jelly jelly;
    private Bread bottomSlice;

    
    public Bread getTopSlice() {
        return topSlice;
    }

    public void setTopSlice(Bread topSlice) {
        this.topSlice = topSlice;
    }

    public PeanutButter getPeanutButter() {
        return peanutButter;
    }

    public void setPeanutButter(PeanutButter peanutButter) {
        this.peanutButter = peanutButter;
    }

    public Jelly getJelly() {
        return jelly;
    }

    public void setJelly(Jelly jelly) {
        this.jelly = jelly;
    }

    public Bread getBottomSlice() {
        return bottomSlice;
    }

    public void setBottomSlice(Bread bottomSlice) {
        this.bottomSlice = bottomSlice;
    }
	
    public boolean equals(PBJSandwich object) { //Checks to see if each sandwich matches one another.
        if (this == object)
            return true;
        if (object == null)
            return false;
        if (getClass() != object.getClass())
            return false;
        PBJSandwich other = object;
        if (bottomSlice == null) {
            if (other.bottomSlice != null)
                return false;
        } else if (!bottomSlice.equals(other.bottomSlice)) 
            return false;
        if (jelly == null) {
            if (other.jelly != null)
                return false;
        } else if (!jelly.equals(other.jelly)) 
            return false;
        if (peanutButter == null) {
            if (other.peanutButter != null)
                return false;
        } else if (!peanutButter.equals(other.peanutButter)) 
            return false;
        if (topSlice == null) {
            if (other.topSlice != null)
                return false;
        } else if (!topSlice.equals(other.topSlice)) 
            return false;
        return true;
    }
    
    
    
    
    
    
    
    
    public String toString() {
        return "PBJSandwich\nTop Slice:\n" + topSlice + "Peanut Butter:\n" + peanutButter + "Jelly:\n" + jelly
                + "Bottom Slice:\n" + bottomSlice + "\n";
    }
	
	
	
}
