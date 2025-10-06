import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Bem-vindo(a) ao Aquarium!");
        Scanner sc = new Scanner(System.in);
        tubaraoMartelo area1 = new tubaraoMartelo("Área dos Tubarões-martelo", "O tubarão-martelo é um predador que consome peixes, cefalópodes, raias e outros tubarões.");
        tubaraoBaleia area2 = new tubaraoBaleia("Área dos Tubarões-baleia", "O tubarão-baleia detém muitos recordes de tamanho no reino animal, sendo de longe o maior vertebrado não mamífero vivo.");
        tubaraotigre area3 = new tubaraotigre("Área das Tubarões-tigre", "O tubarão-tigre é um tubarão da família dos Carcharhinidae de águas tropicais e subtropicais, encontrado em diferentes ambientes e comum no Nordeste do Brasil.");

        String opcoes = """
                ===ÁREAS PARA EXPLORAR===
                1. Área dos Tubarões-martelo
                2. Área dos Tubarões-baleia
                3. Área das Tubarões-tigre
                """;
        System.out.println(opcoes);

        System.out.println("Escolha uma área para visitar: ");
        int choice = sc.nextInt();

        switch (choice){
            case 1 -> area1.info();
            case 2 -> area2.info();
            case 3 -> area3.info();
            default -> System.out.println("Opção inválida");
        }
    }
}