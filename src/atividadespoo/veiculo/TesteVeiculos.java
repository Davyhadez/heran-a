package atividadespoo.veiculo;

public class TesteVeiculos {
    public static void main(String[] args) {
        Veiculo[] frota = new Veiculo[3];

        frota[0] = new Carro("Fiat", "Cronos", 4);
        frota[1] = new Moto("Yamaha", "MT-07", 600);
        frota[2] = new Carro("Ford", "Ford Raptor", 2);

        for (Veiculo v : frota) {
            v.exibirInfo();
            System.out.println("-----------------------");
        }
    }
}
