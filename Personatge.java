package Entregues.PE08_2;

import java.util.ArrayList;

public class Personatge {

    private String nom;
    private int edat;
    private String raça;
    private double salut;
    private double mana;
    private double força;
    private double destresa;
    private double constitucio;
    private double inteligencia;
    private double saviesa;
    private double carisma;
    private int sort;  //Atribut afegit per mi

    private double ultimDany;

    private ArrayList<Arma> armes;  
    private Arma armaEquipada;


    public Personatge(){
        armes = new ArrayList<>(); //Inicialitzo l'ArrayList en el constructor
        crearArmes();
    }

    public Personatge(String nom, int edat, String raça, double força, double destresa, double constitucio, double inteligencia, double saviesa, double carisma, int sort){
                      //No poso les variables "salut" i "mana" al constructor perquè no s'utilitzen, es recalculen
       
        this.nom = nom;
        this.edat = edat;     
        this.raça = raça;
        this.salut = constitucio * 50;   //Aquí, faig els càlculs que demana l'activitat
        this.mana = inteligencia * 30;
        this.força = força;
        this.destresa = destresa;
        this.constitucio = constitucio;
        this.inteligencia = inteligencia;
        this.saviesa = saviesa;
        this.carisma = carisma;
        this.sort = sort;

        armes = new ArrayList<>();  //Inicialitzo l'ArrayList en el segon constructor

        crearArmes();
    }


    //SETTERS I GETTERS
    public void setNom(String nom){
        this.nom = nom;
    }

    public String getNom(){
        return this.nom;
    }

    public void setEdat(int edat){
        this.edat = edat;
    }

    public int getEdat(){
        return this.edat;
    }

    public void setRaça(String raça){
        this.raça = raça;
    }

    public String getRaça(){
        return this.raça;
    }

    public void setForça(double força){
        this.força = força;
    }

    public double getForça(){
        return this.força;
    }

    public void setDestresa(double destresa){
        this.destresa = destresa;
    }

    public double getDestresa(){
        return this.destresa;
    }

    public void setConstitucio(double constitucio){
        this.constitucio = constitucio;
    }

    public double getConstitucio(){
        return this.constitucio;
    }

    public void setInteligencia(double inteligencia){
        this.inteligencia = inteligencia;
    }

    public double getInteligencia(){
        return this.inteligencia;
    }


    public void setSaviesa(double saviesa){
        this.saviesa = saviesa;
    }

    public double getSaviesa(){
        return this.saviesa;
    }

    public void setCarisma(double carisma){
        this.carisma = carisma;
    }

    public double getCarisma(){
        return this.carisma;
    }


    public void setSalut(double salut){
        this.salut = salut;
    }

    public double getSalut(){
        return this.salut;
    }

    public void setMana(double mana){
        this.mana = mana;
    }

    public double getMana(){
        return this.mana;
    }

    public void setSort(int sort){
        this.sort = sort;
    }

    public double getSort(){
        return this.sort;
    }




    public Arma getarmaEquipada(){
        return armaEquipada;
    }    

    public double getUltimDany(){
        return ultimDany;
    }



    //ALTRES MÈTODES

    public double atacar(){

        double dany = 0;

        if (armaEquipada == null || !armaEquipada.getMagica()) {
            
            double danyArma = 0;

            if(armaEquipada != null){
                danyArma = armaEquipada.getDany();
            }

            dany = força * (1 + danyArma / 100);

        }
        else{
            dany = armaEquipada.getDany() * inteligencia / 100;
        }

        ultimDany = dany;

        return dany;

    }


    public void defensar(double dany){

        dany = dany / 2; //Al defensar-se el dany es redueix a la meitat

        salut = salut - dany;

        if (salut < 0) {  //Si al restar el dany, quedés un número negatiu, ho evitem
            salut = 0;
        }

    }


    public void crearArmes(){
        Arma espasaFisica = new Arma("Claymore","Espasa", false, 70);
        Arma espasaMagica = new Arma("Zweihander", "Espasa", true, 55);

        Arma destralFisica = new Arma("Soulreaper", "Destral", false, 50);
        Arma destralMagica = new Arma("Gravemire", "Destral", true, 65);

        Arma bastoFisica = new Arma("Luminar", "Bastó", false, 25);
        Arma bastoMagica = new Arma("Aetherion", "Bastó", true, 60);

        Arma arcFisica = new Arma("Arcanum", "Arc", false, 35);
        Arma arcMagica = new Arma("Avelyn", "Arc", true, 50);

        armes.add(espasaFisica);
        armes.add(espasaMagica);
        armes.add(destralFisica);
        armes.add(destralMagica);
        armes.add(bastoFisica);
        armes.add(bastoMagica);
        armes.add(arcFisica);
        armes.add(arcMagica);

    }

    public void mostrarArmes(){
        for(int i=0; i<armes.size(); i++){
            System.out.println("\n(" + (i+1) + ")" + armes.get(i));
            System.out.println();
        }
    }    




    public boolean canviarArma(int posicio, Arma armaRival){

        if (posicio < 0 || posicio >= armes.size()) {
            System.out.println("Posició incorrecta");
            return false;
        }


        Arma armaNova = armes.get(posicio);

        if (armaNova == armaRival) {
            System.out.println("ERROR: No pots agafar l'arma del rival");
            return false;
        }


        if (armaNova.getMagica() && inteligencia < 10) {
            System.out.println("No pots equipar aquesta arma màgica");
            System.out.println("Necessites més intel·ligència");
            return false;
        }

        armaEquipada = armaNova;

        System.out.println("Arma equipada: " + armaEquipada.getNom());
        return true;
    }


    public ArrayList<Arma> getArmes(){
        return armes;
    }



    public void regenerarVida(){

        double salutMax;

        salut = salut + constitucio * 3;
        salutMax = constitucio * 50;

        //Si al regenerar vida ens dóna un valor de salut superior al màxim passa a ser el valor màxim 
        if (salut > salutMax) {
            salut = salutMax;
        }
    }


    public void regenerarMana(){

        double manaMax;

        mana = mana + inteligencia * 2;
        manaMax = inteligencia * 30;

        //Fem el mateix que amb regenerarSalut
        if (mana > manaMax) {
            mana = manaMax;
        }
    }


    public boolean esquivar(){

        double probabilitat = (destresa - 5) * 3.33;

        int numeroAleatori = (int)(Math.random()*100) + 1;

        if (numeroAleatori <= probabilitat) {
            return true;
        }

        return false;

    }


    public void rebreDanyAtac(double dany){

        salut = salut - dany;

        if (salut < 0) {
            salut = 0;
        }
    }


    public void afegirArma(Arma variableArma){
        armes.add(variableArma);
    }


    public double atacCritic(double dany){ //Mètode afegit per mi

        int numeroAleatori;

        //Depenent del valor que tinguem a l'atribut sort, tindrem més possibilitat de fer un atac crític (+20 punts de dany)
        
        if (sort >= 15) {

            numeroAleatori = (int)(Math.random()*10) + 1;


            if (numeroAleatori == 7) {

                dany = dany + 20;
            }           
        }

        else if (sort >= 10 && sort < 15) {

            numeroAleatori = (int)(Math.random()*20) + 1;


            if (numeroAleatori == 7) {

                dany = dany + 20;
            }           
        }

        else if (sort >= 5 && sort < 10) {

            numeroAleatori = (int)(Math.random()*30) + 1;


            if (numeroAleatori == 7) {

                dany = dany + 20;
            }           
        }

        return dany;
    }


    public String toString(){

        String info = "";

        info = "Nom: " + this.nom + "\nEdat: " + edat + "\nSalut: " + salut + "\nMana: " + mana + "\nForça: " + força + "\nDestresa: " + destresa + "\nConstitució: " + constitucio + "\nIntel·ligència: " + inteligencia + "\nSaviesa: " + saviesa + "\nCarisma: " + carisma + "\nSort: " + sort;

        return info;
    }

}