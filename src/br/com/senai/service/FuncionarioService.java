package br.com.senai.service;

import br.com.senai.entity.Endereco;
import br.com.senai.entity.Funcionario;
import br.com.senai.entity.Pessoa;

public class FuncionarioService {

    public void cadastrarFuncionario() {
        Funcionario carlos = new Funcionario();

        carlos.setNome("Carlos");
        carlos.setEmail("carlos@gmail.com");
        carlos.setMatricula("123qwe");

        Funcionario pedro = new Funcionario("456rty", "pedro@gmail.com", 2545.73, "secretária", "Pedro", 23);

        System.out.println("Nome: " + carlos.getNome());
        System.out.println("Idade: " + carlos.getIdade());
        System.out.println("Matrícula: " + carlos.getMatricula());
        System.out.println("Função: " + carlos.getFuncao());
        System.out.println("Salário: R$ " + carlos.getSalario());
        System.out.println("E-mail: " + carlos.getEmail());

        System.out.println("#############################################");

        System.out.println("Nome: " + pedro.getNome());
        System.out.println("Idade: " + pedro.getIdade());
        System.out.println("Matrícula: " + pedro.getMatricula());
        System.out.println("Função: " + pedro.getFuncao());
        System.out.println("Salário: R$ " + pedro.getSalario());
        System.out.println("E-mail: " + pedro.getEmailfuncionario());

        System.out.println("#############################################");

        Pessoa lais = new Pessoa();
        lais.setNome("Lais");
        lais.setIdade(26);
        lais.setCpf("012.345.789-30");
        lais.setEmail("lais@gmail.com");

        Endereco enderecoLais = new Endereco();
        enderecoLais.setPais("BR");
        enderecoLais.setEstado("SC");
        enderecoLais.setCidade("Jaraguá");
        enderecoLais.setBairro("84");
        enderecoLais.setRua("123");
        lais.setEndereco(enderecoLais);

        lais.setEndereco(new Endereco("Brasil", "SC", "Jaraguá", "99", "abc"));

        //lais.setEndereco("Brasil", "SC", "Jaraguá", "99", "abc");
    }


}
