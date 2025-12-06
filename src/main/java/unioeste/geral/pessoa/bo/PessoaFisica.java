package unioeste.geral.pessoa.bo;

import unioeste.geral.endereco.bo.EnderecoEspecifico;

import java.io.Serializable;
import java.util.List;

public class PessoaFisica extends Pessoa implements Serializable {
    private String cpf;
    private String primeiroNome;
    private String sobreNome;

    public PessoaFisica() {
    }

    public PessoaFisica(String cpf, String primeiroNome, String sobreNome) {
        this.cpf = cpf;
        this.primeiroNome = primeiroNome;
        this.sobreNome = sobreNome;
    }

    public PessoaFisica(Long id, String nome, String nomeSocial, EnderecoEspecifico enderecoResidencial, List<Fone> fones, List<Email> emails, String cpf, String primeiroNome, String sobreNome) {
        super(id, nome, nomeSocial, enderecoResidencial, fones, emails);
        this.cpf = cpf;
        this.primeiroNome = primeiroNome;
        this.sobreNome = sobreNome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getPrimeiroNome() {
        return primeiroNome;
    }

    public void setPrimeiroNome(String primeiroNome) {
        this.primeiroNome = primeiroNome;
    }

    public String getSobreNome() {
        return sobreNome;
    }

    public void setSobreNome(String sobreNome) {
        this.sobreNome = sobreNome;
    }
}
