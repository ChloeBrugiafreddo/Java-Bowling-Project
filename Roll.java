class Roll {
    private int nbPins;
    

    public Roll(int nbPins) {
        this.nbPins = nbPins;
    }

    public int getNbPins() { 
        return nbPins; 
    }
    public void setNbPins(int nbPins) { 
        this.nbPins = nbPins; 
    }

    public boolean isStrike() { 
        return nbPins == 10; 
    }



    public String toString() {
        if (nbPins == 0) {
            return "-";
        }
        if (nbPins == 10) {
            return "X";
        }
        return "" + nbPins;
    }
}