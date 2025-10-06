public class tubaraotigre extends Areas{
    public tubaraotigre(String name, String description){
        super(name, description);
    }

    public void info(){
        System.out.println("Nome: " + getName() + "\n" + "Descrição: " + getDescription());
        System.out.println("===========================");
        System.out.println("_____Sobre_____");
        System.out.println("- Um tubarão-tigre pode ter até 3 mil dentes ao longo da vida, pois perde e substitui continuamente as fileiras de dentes");
        System.out.println("- É um animal tipicamente solitário e altamente migratório.");
        System.out.println("- Sua dieta é extremamente diversificada, incluindo uma ampla variedade de presas marinhas.");
    }
}