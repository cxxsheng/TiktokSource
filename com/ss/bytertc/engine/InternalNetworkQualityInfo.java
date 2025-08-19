package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class InternalNetworkQualityInfo {
    public double fractionLost;
    public int rtt;
    public int rxNetQuality;
    public int totalBandwidth;
    public int txNetQuality;
    public String uid;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid=");
        sb.append(this.uid);
        sb.append(",fractionLost=");
        sb.append(this.fractionLost);
        sb.append(",rtt=");
        sb.append(this.rtt);
        sb.append(",totalBandwidth=");
        sb.append(this.totalBandwidth);
        sb.append(",txNetQuality=");
        sb.append(this.txNetQuality);
        sb.append(",rxNetQuality=");
        sb.append(this.rxNetQuality);
        return StringBuilderCache.release(sb);
    }

    public InternalNetworkQualityInfo(double d, int i, int i2, int i3, int i4) {
        this.uid = "";
        this.fractionLost = d;
        this.rtt = i;
        this.totalBandwidth = i2;
        this.txNetQuality = i3;
        this.rxNetQuality = i4;
    }

    public static InternalNetworkQualityInfo create(String str, double d, int i, int i2, int i3, int i4) {
        return new InternalNetworkQualityInfo(str, d, i, i2, i3, i4);
    }

    public InternalNetworkQualityInfo(String str, double d, int i, int i2, int i3, int i4) {
        this.uid = str;
        this.fractionLost = d;
        this.rtt = i;
        this.totalBandwidth = i2;
        this.txNetQuality = i3;
        this.rxNetQuality = i4;
    }
}
