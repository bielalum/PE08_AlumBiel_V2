package Entregues.PE08_2;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;


public class Joc {

    private ArrayList<Personatge> personatges = new ArrayList<>();
    private Personatge jugador1;
    private Personatge jugador2;

    public static void main(String[] args) {
        Joc p = new Joc();
        p.principal();
    }    
    
    public void principal() {

        Scanner esc = new Scanner(System.in);

        boolean sortirMenu = false;

        int opcio;

        System.out.println("\nBENVINGUT A AQUEST VIDEOJOC RPG");

        do{
            System.out.println("\n====================");
            System.out.println("------- MENU -------");
            System.out.println("====================");
            System.out.println("1. Crear personatge");
            System.out.println("2. Escollir personatge");
            System.out.println("3. Jugar");
            System.out.println("4. Sortir");

            System.out.print("\nTria una opció: ");
            opcio = esc.nextInt();

            switch (opcio) {
                case 1:
                    crearPersonatge(esc);
                    break;


                case 2:
                    escollirPersonatge(esc);
                    break;


                case 3:
                    jugar(esc);
                    break;
                    
                    
                case 4:
                    sortirMenu = true;
                    System.out.println("Sortint del joc...");
                    break;                    


            
                default:
                    System.out.println("Opció incorrecta");
                    break;
            }

            
        }while (!sortirMenu);

        esc.close();
    }


    public void crearPersonatge(Scanner esc) {
        String nom, raça = "";
        int edat = 0, opcioRaça = 0, sort;
        double força = 0, destresa = 0, constitucio = 0, inteligencia = 0, saviesa = 0, carisma = 0;
        boolean edatCorrecta = true;



        System.out.print("Nom: ");
        nom = esc.next();


        do{
            try{

            System.out.print("Edat: ");
            edat = esc.nextInt();

            if (edat < 1) {
                System.out.println("ERROR: Introdueix un número enter positiu.");
                edatCorrecta = false;
            }
            else{
                edatCorrecta = true;
            }

            }catch(InputMismatchException e){
                System.out.println("ERROR: Introdueix un número enter");
                edatCorrecta = false;
                esc.nextLine();
            }


        }while(!edatCorrecta);

        


        boolean raçaCorrecta;

        do{
            raçaCorrecta = true;
            try{
            System.out.print("Raça (1. Humà / 2. Elf / 3. Orc / 4. Nan)");
            System.out.print("\nTria una opció escrivint el seu número: ");
            opcioRaça = esc.nextInt();


            if (opcioRaça > 4 || opcioRaça < 1) {
                System.out.println("ERROR: Opció incorrecta");
                raçaCorrecta = false;
            }


            }catch(InputMismatchException e){
                System.out.println("ERROR: Escull un número correcte");
                raçaCorrecta = false;
            }


         }while(!raçaCorrecta);
       
            switch (opcioRaça) {
                case 1:
                    raça = "Humà";
                    break;

                case 2:
                    raça = "Elf";
                    break;

                case 3:
                    raça = "Orc";
                    break;

                case 4:
                    raça = "Nan";
                    break;
            }
        

            System.out.print("Vols afegir les estadístiques de forma manual (S/N)? ");
            String respostaManualONo = esc.next();
            boolean manualONo = respostaManualONo.equalsIgnoreCase("S");



            double sumaCaracteristiques = 0;

            if (manualONo){
                do{
                    do{
                        System.out.print("Força (5-20): ");
                        força = esc.nextDouble();   
                        
                        if (força < 5 || força > 20) {
                            System.out.println("ERROR: Introdueix un número dins del rang");
                        }

                    }while(força < 5 || força > 20);


                    do{
                        System.out.print("Destresa (5-20): ");
                        destresa = esc.nextDouble();   
                        
                        if (destresa < 5 || destresa > 20) {
                            System.out.println("ERROR: Introdueix un número dins del rang");
                        }

                    }while(destresa < 5 || destresa > 20);
                    
                    
                    do{
                        System.out.print("Constitució (5-20): ");
                        constitucio = esc.nextDouble();   
                        
                        if (constitucio < 5 || constitucio > 20) {
                            System.out.println("ERROR: Introdueix un número dins del rang");
                        }

                    }while(constitucio < 5 || constitucio > 20);


                    do{
                        System.out.print("Intel·ligència (5-20): ");
                        inteligencia = esc.nextDouble();   
                        
                        if (inteligencia < 5 || inteligencia > 20) {
                            System.out.println("ERROR: Introdueix un número dins del rang");
                        }

                    }while(inteligencia < 5 || inteligencia > 20);


                    do{
                        System.out.print("Saviesa (5-20): ");
                        saviesa = esc.nextDouble();   
                        
                        if (saviesa < 5 || saviesa > 20) {
                            System.out.println("ERROR: Introdueix un número dins del rang");
                        }

                    }while(saviesa < 5 || saviesa > 20);


                    do{
                        System.out.print("Carisma (5-20): ");
                        carisma = esc.nextDouble();   
                        
                        if (carisma < 5 || carisma > 20) {
                            System.out.println("ERROR: Introdueix un número dins del rang");
                        }

                    }while(carisma < 5 || carisma > 20);


                    do{
                        System.out.print("Sort (5-20): ");
                        sort = esc.nextInt();   
                        
                        if (sort < 5 || sort > 20) {
                            System.out.println("ERROR: Introdueix un número dins del rang");
                        }

                    }while(sort < 5 || sort > 20);



                    sumaCaracteristiques = força + destresa + constitucio + inteligencia + saviesa + carisma + sort;

                    if (sumaCaracteristiques !=70) {
                        System.out.println("\nERROR: La suma de les característiques ha de ser 70");
                        System.out.println("Torna a introduir les dades\n");
                    }               

                }while(sumaCaracteristiques != 70);
            }

            else{ //Multiplico per 15 perquè Math.random() genera números entre 0 i 1, així amplio el rang (aprox entre 5 i 20)
                força = 5 + Math.random()*15;
                destresa = 5 + Math.random()*15;
                constitucio = 5 + Math.random()*15;
                inteligencia = 5 + Math.random()*15;
                saviesa = 5 + Math.random()*15;
                carisma = 5 + Math.random()*15;

                //Aquí multiplico per 16 perquè després de convertir a int el rang sigui entre 0 i 15, així, si li sumo 5, obtinc valors entre 5 i 20.
                sort = 5 + (int)(Math.random()*16);

                sort = 70 - (int)(força + destresa + constitucio + inteligencia + saviesa + carisma);
            
                if (sort < 5) {
                    sort = 5;
                }
                if (sort > 20) {
                    sort = 20;
                }
            
            }


        Personatge personatgeNou = null; //Declaro una variable de tipus personatge i la inicialitzo com a null, per posteriorment guardar-hi el personatge segons la raça

        switch (opcioRaça) { //Segons el número que escrigui l'usuari se li asignarà una raça a personatgeNou
            case 1:
                personatgeNou = new Huma(nom, edat, força, destresa, constitucio, inteligencia, saviesa, carisma, sort);
                break;
        
            case 2:
                personatgeNou = new Elf(nom, edat, força, destresa, constitucio, inteligencia, saviesa, carisma, sort);
                break;

            case 3:
                personatgeNou = new Orc(nom, edat, força, destresa, constitucio, inteligencia, saviesa, carisma, sort);
                break;

            case 4:
                personatgeNou = new Nan(nom, edat, força, destresa, constitucio, inteligencia, saviesa, carisma, sort);
                break;
        }


        personatges.add(personatgeNou); //Afegim el personatge nou a la llista de personatges

        System.out.println("\nPersonatge creat");
    }


    public void escollirPersonatge(Scanner esc){

        if (personatges.size() < 2) {
            System.out.println("\nERROR: Es necessiten almenys dos personatges.");
            return;
        }


        System.out.println("\nLLISTA DE PERSONATGES");

        for(int i = 0; i < personatges.size(); i++){
            System.out.println("\nPersonatge " + (i + 1));
            System.out.println(personatges.get(i));
        }

        int posicio1 = - 1, posicio2 = -1;


        //Jugador 1
        do{
            try{
                System.out.print("\nJugador 1: ");
                posicio1 = esc.nextInt();

                if (posicio1 < 1 || posicio1 > personatges.size()) {
                    System.out.println("ERROR: Escriu el número corresponent a un personatge.");
                }

            }catch(InputMismatchException e){
                System.out.println("ERROR: Escriu el número corresponent a un personatge");
                esc.nextLine();
                posicio1 = -1;
            }
        }while(posicio1 < 1 || posicio1 > personatges.size());

        posicio1 = posicio1 -1;
        jugador1 = personatges.get(posicio1);



        //Jugador 2
        do{
            try{
                System.out.print("\nJugador 2: ");
                posicio2 = esc.nextInt();

                if (posicio2 < 1 || posicio2 > personatges.size()) {
                    System.out.println("ERROR: Escriu el número corresponent a un personatge.");
                }
                else if(posicio2 == (posicio1 + 1)){
                    System.out.println("ERROR: No pots escollir el mateix personatge");
                    posicio2 = -1;
                }

            }catch(InputMismatchException e){
                System.out.println("ERROR: Escriu el número corresponent a un personatge");
                esc.nextLine();
                posicio2 = -1;
            }
        }while(posicio2 < 1 || posicio2 > personatges.size());

        posicio2 = posicio2 -1;
        jugador2 = personatges.get(posicio2);


        System.out.println("\nPersonatges escollits");
        System.out.println("\nJugador 1: " + jugador1.getNom());
        System.out.println("\nJugador 2: " + jugador2.getNom());


    }

    public void jugar(Scanner esc){
        if (jugador1 == null || jugador2 == null) {
            System.out.println("\nERROR: Escull els personatges abans de jugar.");
            return;
        }

        System.out.println("COMENÇA EL COMBAT");
        System.out.println("\n" + jugador1.getNom() + " VS " + jugador2.getNom());

        //Equipar armes
        System.out.println("\nJugador 1");
        System.out.println("\nTria l'arma inicial");
        mostrarISeleccionarArma(jugador1, null, esc);
        System.out.println("\nJugador 2");
        System.out.println("\nTria l'arma inicial");

        mostrarISeleccionarArma(jugador2, jugador1.getarmaEquipada(), esc);

        while(jugador1.getSalut() > 0 && jugador2.getSalut() > 0){
            //Torn jugador 1
            System.out.println("\nTorn de " + jugador1.getNom());

            jugador1.regenerarVida();
            jugador1.regenerarMana();

            //Preguntar canvi d'arma
            System.out.print("Vols canviar d'arma abans d'atacar o defensar-te (S/N)? ");
            String respostaCanviArma = esc.next();

            if (respostaCanviArma.equalsIgnoreCase("S")) {
                mostrarISeleccionarArma(jugador1, jugador2.getarmaEquipada(), esc);
            }



            System.out.print("Què vols fer? (A = Atacar, D = Defensar): ");
            String accioJug1 = esc.next();

            if (accioJug1.equalsIgnoreCase("A")) {
                double dany = jugador1.atacar();

                if (jugador2.esquivar()) {
                    System.out.println(jugador2.getNom() + " ha esquivat l'atac.");
                }
                else{
                    jugador2.defensar(dany);
                    System.out.println(jugador1.getNom() + " ha atacat a " + jugador2.getNom());
                    System.out.println("Dany ocasionat: " + String.format("%.2f", jugador1.getUltimDany()) + " | Salut del rival: " + String.format("%.2f", jugador2.getSalut()));
                    
                    if (jugador2.getSalut() <= 0) { //Si la salut és 0 o menys, surt del bucle perque ha acabat la partida
                        break;
                    }
                }
            }
            else{
                System.out.println(jugador1.getNom() + " es defensa.");
            }

           if (jugador2.getSalut() <= 0) {
                break;
           }


            //Torn jugador 2
            System.out.println("\nTorn de " + jugador2.getNom());

            jugador2.regenerarVida();
            jugador2.regenerarMana();

            System.out.print("Què vols fer? (A = Atacar, D = Defensar): ");
            String accioJug2 = esc.next();

            if (accioJug2.equalsIgnoreCase("A")) {
                double dany = jugador2.atacar();

                if (jugador1.esquivar()) {
                    System.out.println(jugador1.getNom() + " ha esquivat l'atac.");
                }
                else{
                    jugador1.defensar(dany);
                    System.out.println(jugador2.getNom() + " ha atacat a " + jugador1.getNom());
                    System.out.println("Dany ocasionat: " + String.format("%.2f", jugador2.getUltimDany()) + " | Salut del rival: " + String.format("%.2f", jugador1.getSalut()));

                    if (jugador1.getSalut() <= 0) {
                        break;
                    }
                }
            }
            else{
                System.out.println(jugador2.getNom() + " es defensa.");
            }

        }

        //Missatge final

        if(jugador1.getSalut() <= 0){
            System.out.println(jugador1.getNom() + " HA MORT");
            System.out.println("\n" + jugador2.getNom() + " ÉS EL GUANYADOR!");
        } 
        else if(jugador2.getSalut() <=0){
            System.out.println(jugador2.getNom() + " HA MORT");
            System.out.println("\n" + jugador1.getNom() + " ÉS EL GUANYADOR!");
        }
    }


    private void mostrarISeleccionarArma(Personatge jugador, Arma armaRival, Scanner esc){
        jugador.mostrarArmes();
        boolean armaCorrecte = false;
        do{
            System.out.print("Tria el número de l'arma: ");
            int posicioArma = esc.nextInt();

            posicioArma = posicioArma -1;

            armaCorrecte = jugador.canviarArma(posicioArma, armaRival);
        }while(!armaCorrecte);
    }

}