package com.example.dto;

public class DashboardResponse {
    private Integer totalEnqs;
    private Integer openEnqs;
    private Integer entrolledEnqs;
    private Integer lostEnqs;

    public Integer getTotalEnqs() {
        return totalEnqs;
    }

    public void setTotalEnqs(Integer totalEnqs) {
        this.totalEnqs = totalEnqs;
    }

    public Integer getOpenEnqs() {
        return openEnqs;
    }

    public void setOpenEnqs(Integer openEnqs) {
        this.openEnqs = openEnqs;
    }

    public Integer getEntrolledEnqs() {
        return entrolledEnqs;
    }

    public void setEntrolledEnqs(Integer entrolledEnqs) {
        this.entrolledEnqs = entrolledEnqs;
    }

    public Integer getLostEnqs() {
        return lostEnqs;
    }

    public void setLostEnqs(Integer lostEnqs) {
        this.lostEnqs = lostEnqs;
    }
}
