public class Passaro extends Animal{
    private String raca;


    public Passaro(String nome, int anoNascimento, String raca){
        super(nome, anoNascimento);
        this.raca = raca;
    }

    @Override
    public void emitirSom(){
        System.out.println("piu piu piu");
    }

}
