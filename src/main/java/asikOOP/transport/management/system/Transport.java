package asikOOP.transport.management.system;

public class Transport {
    private long id;
    private boolean busTaxi;
    private String model;

    public Transport() {}

    public Transport(long id, boolean busTaxi, String model) {
        this.id = id;
        this.busTaxi = busTaxi;
        this.model = model;
    }

    public long getId() { return id; }
    public boolean isBusTaxi() { return busTaxi; }
    public String getModel() { return model; }

    public void setId(long id) { this.id = id; }
    public void setBusTaxi(boolean busTaxi) { this.busTaxi = busTaxi; }
    public void setModel(String model) { this.model = model; }
}
