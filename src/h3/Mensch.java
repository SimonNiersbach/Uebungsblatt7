package h3;

public class Mensch {
    public String name = "/";
    public int gebJahr = 1999;
    public int alter = 0;

    public void setName(String pName){
        name = pName;
    }

    public void setGebJahr(int pGebJahr){
            gebJahr = pGebJahr;
    }

    public void setAlter(){
        alter = 2025 - gebJahr;
    }


    public String getName(){
        return name;
    }

    public int getGebJahr(){
        return gebJahr;
    }

    public int getAlter(){
        return alter;
    }

}
