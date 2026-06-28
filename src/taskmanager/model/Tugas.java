package taskmanager.model;

public class Tugas {
    private int    id;          // primary key dari database
    private String judul;
    private String deadline;
    private String prioritas;
    private String status;

    public Tugas(int id, String judul, String deadline,
                 String prioritas, String status) {
        this.id        = id;
        this.judul     = judul;
        this.deadline  = deadline;
        this.prioritas = prioritas;
        this.status    = status;
    }

    public Tugas(String judul, String deadline,
                 String prioritas, String status) {
        this(0, judul, deadline, prioritas, status);
    }

    public int    getId()       { return id;        }
    public String getJudul()    { return judul;     }
    public String getDeadline() { return deadline;  }
    public String getPrioritas(){ return prioritas; }
    public String getStatus()   { return status;    }

    public void setJudul(String judul)       { this.judul     = judul;     }
    public void setDeadline(String deadline) { this.deadline  = deadline;  }
    public void setPrioritas(String p)       { this.prioritas = p;         }
    public void setStatus(String status)     { this.status    = status;    }
}
