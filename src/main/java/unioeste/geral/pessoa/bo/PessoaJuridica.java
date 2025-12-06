package unioeste.geral.pessoa.bo;

import unioeste.geral.endereco.bo.EnderecoEspecifico;

import java.io.Serializable;
import java.util.List;

public class PessoaJuridica extends Pessoa implements Serializable {
    private String cnpj;

    public PessoaJuridica() {
    }

    public PessoaJuridica(String cnpj) {
        this.cnpj = cnpj;
    }

    public PessoaJuridica(Long id, String nome, String nomeSocial, EnderecoEspecifico enderecoResidencial, List<Fone> fones, List<Email> emails, String cnpj) {
        super(id, nome, nomeSocial, enderecoResidencial, fones, emails);
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
}
