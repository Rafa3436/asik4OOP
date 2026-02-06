package asikOOP.transport.management.system;

public class TransportRequest {
    private boolean busTaxi;
    private String model;

    public boolean isBusTaxi() { return busTaxi; }
    public String getModel() { return model; }

    public void setBusTaxi(boolean busTaxi) { this.busTaxi = busTaxi; }
    public void setModel(String model) { this.model = model; }
}
