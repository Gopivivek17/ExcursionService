package com.cruiseline.modules.excursion.client.dto;

/** Minimal voyage info excursion-service needs (name, status, ports of call). */
public class VoyageInfo {
    private Long voyageId;
    private String voyageName;
    private String status;
    private String portsOfCall;   // comma-separated, e.g. "Barcelona, Naples, Rome"

    public VoyageInfo() {
    }

    public Long getVoyageId() { return voyageId; }
    public String getVoyageName() { return voyageName; }
    public String getStatus() { return status; }
    public String getPortsOfCall() { return portsOfCall; }
    public void setVoyageId(Long voyageId) { this.voyageId = voyageId; }
    public void setVoyageName(String voyageName) { this.voyageName = voyageName; }
    public void setStatus(String status) { this.status = status; }
    public void setPortsOfCall(String portsOfCall) { this.portsOfCall = portsOfCall; }
}
