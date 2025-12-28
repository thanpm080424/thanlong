package com.example.server.model;

public class XeCu {
    private String bienSo;
    private String tenXe;
    private String giaBan;

    public XeCu(String bienSo, String tenXe, String giaBan) {
        this.bienSo = bienSo;
        this.tenXe = tenXe;
        this.giaBan = giaBan;
    }

    public String getBienSo() { return bienSo; }
    public String getTenXe() { return tenXe; }
    public String getGiaBan() { return giaBan; }

    @Override
    public String toString() {
        return bienSo + " - " + tenXe + " - " + giaBan + " triệu";
    }
}