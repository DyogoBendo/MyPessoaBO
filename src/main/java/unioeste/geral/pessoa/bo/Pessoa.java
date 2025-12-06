package unioeste.geral.pessoa.bo;

import unioeste.geral.endereco.bo.EnderecoEspecifico;

import java.io.Serializable;
import java.util.List;

public abstract class Pessoa implements Serializable {
    private Long id;
    private String nome;
    private String nomeSocial;
    private EnderecoEspecifico enderecoResidencial;
    private List<Fone> fones;
    private List<Email> emails;

    public Pessoa() {
    }

    public Pessoa(Long id, String nome, String nomeSocial, EnderecoEspecifico enderecoResidencial, List<Fone> fones, List<Email> emails) {
        this.id = id;
        this.nome = nome;
        this.nomeSocial = nomeSocial;
        this.enderecoResidencial = enderecoResidencial;
        this.fones = fones;
        this.emails = emails;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNomeSocial() {
        return nomeSocial;
    }

    public void setNomeSocial(String nomeSocial) {
        this.nomeSocial = nomeSocial;
    }

    public EnderecoEspecifico getEnderecoResidencial() {
        return enderecoResidencial;
    }

    public void setEnderecoResidencial(EnderecoEspecifico enderecoResidencial) {
        this.enderecoResidencial = enderecoResidencial;
    }

    public List<Fone> getFones() {
        return fones;
    }

    public void setFones(List<Fone> fones) {
        this.fones = fones;
    }

    public List<Email> getEmails() {
        return emails;
    }

    public void setEmails(List<Email> emails) {
        this.emails = emails;
    }
}
