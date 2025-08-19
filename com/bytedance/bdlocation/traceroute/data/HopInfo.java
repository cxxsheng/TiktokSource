package com.bytedance.bdlocation.traceroute.data;

import java.util.List;

/* loaded from: classes41.dex */
public class HopInfo {
    public int hop;
    public List<HopData> hopData;

    public int getHop() {
        return this.hop;
    }

    public List<HopData> getHopData() {
        return this.hopData;
    }

    public void setHop(int i) {
        this.hop = i;
    }

    public void setHopData(List<HopData> list) {
        this.hopData = list;
    }
}
