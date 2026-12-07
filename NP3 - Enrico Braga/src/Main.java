public class Main {
    public static void main(String[] args) {

        Passaro passaro1 = new Passaro("Passarinho", 2026, "Calopsita");

        Gato gato1 = new Gato("Frajola", 2016, "ViraLata");

        Cachorro cachorro1 = new Cachorro("Jubileu", 2022, "Shitszu");

        Clinica clinica = new Clinica("Clinica AuKiMia","0");

        Veterinario veterinario1 = new Veterinario("Chris");



        try {
            veterinario1.examinar(passaro1);
            veterinario1.examinar(cachorro1);

            gato1.emitirSom();
            gato1.brincar();

            passaro1.emitirSom();
            passaro1.alimentar();
        }
        catch (NullPointerException){
            System.out.printf("Erro!");
        }

    }

}