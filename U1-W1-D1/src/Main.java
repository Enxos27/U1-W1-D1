void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
//    Esercizio 1
    Es1 esercizio1 = new Es1();

//    Test metodo moltiplicazione
    int ris = esercizio1.moltiplica(10, 2);
    System.out.println("Il valore risultante dalla moltiplicazione è: " + ris);

//    Test metodo concatenazione
    String risConcatenazione = esercizio1.concatena("Ciao", 17);
    System.out.println("Il risultato della concatenazione è: " + risConcatenazione);

//    Test metodo inserisciInArray
    String[] array = {"a", "b", "c", "d", "e"};
    String[] nuovoArray = esercizio1.inserisciInArray(array, "Prova");
    for (int i = 0; i < nuovoArray.length; i++) {
        System.out.println("Posizione " + (i + 1) + " dell'array: " + nuovoArray[i]);
    }

//    Esercizio 2
    Es2 esercizio2 = new Es2();
//    Test metodo concatenazione di 3 stringhe
    System.out.println("Inserisci 3 parole per concatenarle normalmente e al contrario");
    System.out.println("Inserisci la prima parola");
    String p1 = scanner.nextLine();
    System.out.println("Inserisci la secona parola");
    String p2 = scanner.nextLine();
    System.out.println("Inserisci la terza parola");
    String p3 = scanner.nextLine();
    esercizio2.concatenaRevers(p1, p2, p3);

//    Esercizio 3

    Es3 esercizio3 = new Es3();

//    Test metodo perimetroRettangolo
    esercizio3.perimetroRettangolo(10, 10);

//    Test metodo pariDispari
    System.out.println("Inserisci un numero per sapere se pari o dispari");
    String numero = scanner.nextLine();
    int pariODispari = esercizio3.pariDispari(Integer.parseInt(numero));
    System.out.println("Calcolo risultati : \n 0-pari \n 1-dispari  \n Il tuo numero è: " + pariODispari);

//    Test metodo perimetroTriangolo

    double areaTriangolo = esercizio3.perimetroTriangolo(11.0, 10.0, 2.0);

    System.out.println("L'area del triangolo è: " + areaTriangolo);

}