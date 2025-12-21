package unioeste.geral.pessoa.bo;

import java.io.Serializable;

public class Email implements Serializable {
    private String enderecoEmail;

    public Email() {
    }

    public Email(String enderecoEmail) {
        this.enderecoEmail = enderecoEmail;
    }

    public String getEnderecoEmail() {
        return enderecoEmail;
    }

    public void setEnderecoEmail(String enderecoEmail) {
        this.enderecoEmail = enderecoEmail;
    }
}
