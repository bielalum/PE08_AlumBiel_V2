package Entregues.PE08_2;

public class Arma {

    private String nom;
    private String tipus;
    private boolean magica;
    private double dany;

    public Arma(){
    }

    public Arma(String nom, String tipus, boolean magica, double dany){
        this.nom = nom;
        this.tipus = tipus;
        this.magica = magica;
        this.dany = dany;
    }


    //SETTERS I GETTERS

    public void setNom(String nom){
        this.nom = nom;
    }

    public String getNom(){
        return this.nom;
    }


    public void setTipus(String tipus){
        this.tipus = tipus;
    }

    public String getTipus(){
        return this.tipus;
    }


    public void setMagica(boolean magica){
        this.magica = magica;
    }

    public boolean getMagica(){
        return this.magica;
    }


    public void setDany(double dany){
        this.dany = dany;
    }

    public double getDany(){
        return this.dany;
    }



    public String toString(){

        String tipusArma, info = "";



        if (magica) {
            tipusArma = "màgica";
        }
        else{
            tipusArma = "física";
        }

        info = "Nom: " + this.nom + "\nTipus: " + this.tipus + "\nClasse: " + tipusArma + "\nDany: " + dany;

        return info;

    }


}
