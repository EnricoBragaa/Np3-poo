public abstract class Animal {
    protected String nome;
    public int anoNascimento;

    public Animal(String nome, int anoNascimento){
        this.nome = nome;
        this.anoNascimento = anoNascimento;
    }

    public void emitirSom(){
        System.out.println("Emitindo som...");
    }

    public void alimentar(){
        System.out.println("Alimentando animal..." + nome);
    }

    public String getNome() {
        return nome;
    }
}
