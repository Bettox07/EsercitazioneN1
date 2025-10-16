public class GestoreGioco {
    int numeroVincente;

    public GestoreGioco(int numeroVincente){
        this.numeroVincente = numeroVincente;
    }

    public void verifica(int num){
        System.out.println("Sono dentro verifica");
        if(num==numeroVincente){
            System.out.println("hai vinto, GASI!!!");
        }else{
            System.out.println("hai perso, SCARSO HAHAHHAHAHA");
        }

    }
}
