package Entregues.PE08_2;

public class Nan extends Personatge {
   
    public Nan(String nom, int edat, double força, double destresa, double constitucio, double inteligencia, double saviesa, double carisma, int sort){

        super(nom, edat, "Nan", força, destresa, constitucio, inteligencia, saviesa, carisma, sort);
    

        //Modificadors racials
        setConstitucio(getConstitucio() + 4);
        setDestresa(getDestresa() - 1);
    }       


    @Override
    public void defensar(double dany){

        dany = dany * 0.75; //Ara, al defensar-se reb un 25% menys de dany que la resta

        super.defensar(dany);

    }    
    
    
    
    @Override
    public void regenerarVida(){

        double vidaMax, novaVida; 
        
        vidaMax = getConstitucio() * 50; //Calcul del màxim de vida
        novaVida = getSalut() + getConstitucio() * 4; //Canvi que demana la activitat 

        if (novaVida > vidaMax) {  //Comprovem que no ens passem del màxim de salut
            setSalut(vidaMax);
        }
        else{
            setSalut(novaVida);
        }

    }

}

