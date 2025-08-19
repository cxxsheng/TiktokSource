package com.bytedance.bdlocation.traceroute.data;

import java.util.List;

/* loaded from: classes41.dex */
public class HopData {
    public List<Double> cost;
    public String host;
    public String ip;

    public List<Double> getCost() {
        return this.cost;
    }

    public String getHost() {
        return this.host;
    }

    public String getIp() {
        return this.ip;
    }

    public void setCost(List<Double> list) {
        this.cost = list;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setIp(String str) {
        this.ip = str;
    }
}
