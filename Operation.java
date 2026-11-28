package org.example;
public class Operation {
    private String type;
    private double operandeA;
    private double operandeB;
    private double resultat;
    public Operation() {}
    public Operation(String type, double operandeA, double operandeB, double resultat) {
        this.type = type;
        this.operandeA = operandeA;
        this.operandeB = operandeB;
        this.resultat = resultat;
    }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getOperandeA() { return operandeA; }
    public void setOperandeA(double operandeA) { this.operandeA = operandeA; }
    public double getOperandeB() { return operandeB; }
    public void setOperandeB(double operandeB) { this.operandeB = operandeB; }
    public double getResultat() { return resultat; }
    public void setResultat(double resultat) { this.resultat = resultat; }
}
