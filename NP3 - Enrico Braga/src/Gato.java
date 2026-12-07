public class Gato extends Animal implements Domesticavel{
    private String raca;

    public Gato(String nome, int anoNascimento, String raca){
        super(nome, anoNascimento);
        this.raca = raca;
    }

    @Override
    public void emitirSom(){
        System.out.println("Miau miau...");
    }

    @Override
    public void brincar() {
        System.out.printf("Brincando com " + nome);
    }

}
