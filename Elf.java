package Entregues.PE08_2;

public class Elf extends Personatge {
   
    public Elf(String nom, int edat, double força, double destresa, double constitucio, double inteligencia, double saviesa, double carisma, int sort){

        super(nom, edat, "Elf", força, destresa, constitucio, inteligencia, saviesa, carisma, sort);
    

        //Modificadors racials
        setDestresa(getDestresa() + 2);
        setInteligencia(getInteligencia() + 2);
    }       

    @Override   //Reemplaço el metode regenerarMana() que es troba a Personatges, ja que per aquest personatge funcionarà diferent
    public void regenerarMana(){

        double manaMax, nouMana; 
        
        manaMax = getInteligencia() * 30; //Calcul del màxim de manà
        nouMana = getMana() + getInteligencia() * 3; //Canvi que demana la activitat 

        if (nouMana > manaMax) {  //Evitem que al regenerar manà es passi del màxim
            setMana(manaMax);
        }
        else{
            setMana(nouMana);
        }
    }


}
