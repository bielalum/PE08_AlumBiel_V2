package Entregues.PE08_2;

public class Orc extends Personatge {
   
    public Orc(String nom, int edat, double força, double destresa, double constitucio, double inteligencia, double saviesa, double carisma, int sort){

        super(nom, edat, "Orc", força, destresa, constitucio, inteligencia, saviesa, carisma, sort);
    

        //Modificadors racials
        setForça(getForça() + 3);
        setConstitucio(getConstitucio() + 1);
    }       


    @Override   //Reemplaço el metode canviarArma() que es troba a Personatges, ja que per aquest personatge funcionarà diferent
    public boolean canviarArma(int posicio, Arma armaRival){

        Arma armaNova = getArmes().get(posicio);

        if (armaNova.getMagica()) { //Si l'arma equipada es màgica surt un missatge
            System.out.println("Ets un orc, no pots equipar un arma màgica");
            return false;
        }

        //Si l'arma no és màgica cridem al mètode original de canviarArma(), el qual inclou les següents comprovacions abans d'equipar-la (intel·ligència suficient, posició correcta...)
        return super.canviarArma(posicio, armaRival);

    }



    @Override //Reemplaço el metode atacar() que es troba a Personatges, ja que per aquest personatge funcionarà diferent
    public double atacar(){
        double dany = super.atacar();  //Crudem al mètode atacar() original
        dany = dany * 1.10;  //+10% de dany
        return dany;

    }

}

