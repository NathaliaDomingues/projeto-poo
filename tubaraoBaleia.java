public class tubaraoBaleia extends Areas{
    public tubaraoBaleia(String name, String description){
    super(name, description);
    }

    public void info(){
        System.out.println("Nome: " + getName() + "\n" + "Descrição: " + getDescription());
        System.out.println("===========================");
        System.out.println("_____Sobre_____");
        System.out.println("- é o maior peixe do mundo, podendo ter mais de 18 metros, e apesar de seu tamanho, é um gigante inofensivo que se alimenta de plâncton.");
        System.out.println("- Sua boca, que pode ter até 1,5 metros de largura, é usada para filtrar pequenas presas da água.");
        System.out.println("- Estes tubarões têm uma longevidade notável, podendo viver entre 80 e 130 anos.");
    }
}