public class Es1 {
    public int moltiplica(int n1, int n2) {
        return n1 * n2;
    }

    public String concatena(String parola, int numero) {
        return parola + numero;
    }

    public String[] inserisciInArray(String[] array, String parola) {
        String[] nuovoArray = new String[6];
        nuovoArray[0] = array[0];
        nuovoArray[1] = array[1];
        nuovoArray[2] = parola;
        nuovoArray[3] = array[2];
        nuovoArray[4] = array[3];
        nuovoArray[5] = array[4];
        return nuovoArray;
    }
}
