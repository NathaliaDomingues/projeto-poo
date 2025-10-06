public class tubaraoMartelo extends Areas{
    public tubaraoMartelo(String name, String description) {
        super(name, description);
    }

    public void info(){
        System.out.println("Nome: " + getName() + "\n" + "Descrição: " + getDescription());
        System.out.println("===========================");
        System.out.println("_____Sobre_____");
        System.out.println("- Os tubarões-martelo têm olhos que permitem que tenham uma visão 360.");
        System.out.println("- Estudos sugerem que tubarões martelo têm um alto nível de inteligência.");
        System.out.println("- A forma peculiar da cabeça do tubarão martelo, conhecida como “cefalóforo”, melhora a sensibilidade a campos elétricos.");
    }
}
