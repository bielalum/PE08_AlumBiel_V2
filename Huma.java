package Entregues.PE08_2;

public class Huma extends Personatge {
   
    //CONSTRUCTOR: posem els atributs de Personatges.java, a excepció de "raça" que és amb el que treballarem
    public Huma(String nom, int edat, double força, double destresa, double constitucio, double inteligencia, double saviesa, double carisma, int sort){


        //CRIDA AL CONSTRUCTOR: posem les mateixes variables que al constructor, reemplaçant la posició de "raça" pel nom d'aquesta raça
        //public Personatge(String nom, int edat, String raça, double força, double destresa, double constitucio, double inteligencia, double saviesa, double carisma, int sort)
        super(nom, edat, "Humà", força, destresa, constitucio, inteligencia, saviesa, carisma, sort);
    


        //Apliquem els modificadors racials
        setForça(getForça() + 1);
        setDestresa(getDestresa() + 1);
        setConstitucio(getConstitucio() + 1);
        setInteligencia(getInteligencia() + 1);
        setSaviesa(getSaviesa() + 1);
        setCarisma(getCarisma() + 1);

    }       
}
