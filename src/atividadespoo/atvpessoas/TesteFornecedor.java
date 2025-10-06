package atividadespoo.atvpessoas;

public class TesteFornecedor {
    public static void main(String[] args) {
        Fornecedor f1 = new Fornecedor("David", "Ananindeua", "1234-5678",
                4000.0, 2200.0);

        System.out.println("Nome: " + f1.getNome());
        System.out.println("Endereço: " + f1.getEndereco());
        System.out.println("Telefone: " + f1.getTelefone());
        System.out.println("Saldo disponível: R$ " + f1.obterSaldo());
    }
}
