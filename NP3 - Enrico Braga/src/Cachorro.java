public class Cachorro extends Animal implements Domesticavel{

    private String raca;

    public Cachorro(String nome, int anoNascimento, String raca){
        super(nome, anoNascimento);
        this.raca = raca;
    }

    @Override
    public void emitirSom(){
        System.out.println("Au au...");
    }

    @Override
    public void brincar() {
        System.out.printf("Brincando com " + nome);
    }
}
