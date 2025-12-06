package unioeste.geral.pessoa.bo;

import java.io.Serializable;

public class Fone implements Serializable {
    private String codigo;
    private DDD ddd;
    private DDI ddi;

    public Fone() {
    }

    public Fone(String codigo, DDD ddd, DDI ddi) {
        this.codigo = codigo;
        this.ddd = ddd;
        this.ddi = ddi;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public DDD getDdd() {
        return ddd;
    }

    public void setDdd(DDD ddd) {
        this.ddd = ddd;
    }

    public DDI getDdi() {
        return ddi;
    }

    public void setDdi(DDI ddi) {
        this.ddi = ddi;
    }
}
