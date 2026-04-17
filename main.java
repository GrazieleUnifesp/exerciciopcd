import java.util.*;

interface Observer {
    void atualizar(String pcd, String campo, double anterior, double novo);
}

class PCD {
    String id, local;
    double temp, ph, umid;
    List<Observer> obs = new ArrayList<>();

    PCD(String id, String local, double temp, double ph, double umid) {
        this.id = id; this.local = local;
        this.temp = temp; this.ph = ph; this.umid = umid;
    }

    void registrar(Observer o)  { obs.add(o); }
    void remover(Observer o)    { obs.remove(o); }

    void set(String campo, double novo) {
        double ant = campo.equals("temp") ? temp : campo.equals("ph") ? ph : umid;
        if (campo.equals("temp")) temp = novo;
        else if (campo.equals("ph")) ph = novo;
        else umid = novo;
        System.out.println("\n[" + id + " | " + local + "] " + campo + ": " + ant + " -> " + novo);
        for (Observer o : obs) o.atualizar(id, campo, ant, novo);
    }
}

class Universidade implements Observer {
    String nome, cidade;

    Universidade(String nome, String cidade) {
        this.nome = nome; this.cidade = cidade;
    }

    public void atualizar(String pcd, String campo, double ant, double novo) {
        System.out.println("  >> " + nome + " (" + cidade + ") notificada");
    }
}

public class Main {
    public static void main(String[] args) {
        PCD pcd1 = new PCD("PCD-AM-01", "Rio Solimoes", 28.5, 7.2, 82.0);
        PCD pcd2 = new PCD("PCD-PA-01", "Rio Tapajos",  27.0, 6.9, 78.5);

        Universidade usp  = new Universidade("USP",  "Sao Paulo");
        Universidade ita  = new Universidade("ITA",  "SJ dos Campos");
        Universidade ufrj = new Universidade("UFRJ", "Rio de Janeiro");
        Universidade ufam = new Universidade("UFAM", "Manaus");

        pcd1.registrar(usp);
        pcd1.registrar(ita);
        pcd1.registrar(ufam);

        pcd2.registrar(ufrj);
        pcd2.registrar(ufam);

        pcd1.set("temp", 31.3);
        pcd2.set("ph",   5.8);

        System.out.println("\n-- ITA cancela monitoramento --");
        pcd1.remover(ita);
        pcd1.set("umid", 88.0);
    }
}