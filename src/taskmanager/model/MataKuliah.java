package taskmanager.model;

public class MataKuliah {
    private String namaMK;
    private String dosen;

    public MataKuliah(String namaMK, String dosen) {
        this.namaMK = namaMK;
        this.dosen  = dosen;
    }

    public String getNamaMK() { return namaMK; }
    public String getDosen()  { return dosen;  }
}
