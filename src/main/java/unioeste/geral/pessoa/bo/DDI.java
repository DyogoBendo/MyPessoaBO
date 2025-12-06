package unioeste.geral.pessoa.bo;

import java.io.Serializable;

public class DDI implements Serializable {
    private Long id;
    private String codigo;

    public DDI() {
    }

    public DDI(Long id, String codigo) {
        this.id = id;
        this.codigo = codigo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}
