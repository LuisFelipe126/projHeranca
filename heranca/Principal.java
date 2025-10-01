package heranca;

public class Principal {

	public static void main(String[] args) {

		Pessoa pessoa = new Pessoa("joao da silva", "(11)9999-9999");
		System.out.println("Pessoa");
		System.out.println("Nome: " + pessoa.getNome());
		System.out.println("telefone: " + pessoa.getTelefone());

		PessoaFisica pessoaFisica = new PessoaFisica("joao da silva", "(11)9999-9999", "111.111.111.01", "23.418.709-8");
		System.out.println("\npessoa fisica: ");
		System.out.println("nome: " + pessoaFisica.getNome());
		System.out.println("telefone: " + pessoaFisica.getTelefone());
		System.out.println("CPF: " + pessoaFisica.getCpf());
		System.out.println("RG: " + pessoaFisica.getRg());

		PessoaJuridica pessoaJuridica = new PessoaJuridica("Empresa XYZ", "(11) 9999-9999", "61.566.506/0001-57");
		System.out.println("\npessoa juridica: ");
		System.out.println("nome: " + pessoaJuridica.getNome());
		System.out.println("telefone: " + pessoaJuridica.getTelefone());
		System.out.println("CPF: " + pessoaJuridica.getCnpj());

	}

}
