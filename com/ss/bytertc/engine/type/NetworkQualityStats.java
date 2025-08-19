package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalNetworkQualityInfo;

/* loaded from: classes8.dex */
public class NetworkQualityStats {
    public double fractionLost;
    public int rtt;
    public int rxQuality;
    public int totalBandwidth;
    public int txQuality;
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
        sb.append(",txQuality=");
        sb.append(this.txQuality);
        sb.append(",rxQuality=");
        sb.append(this.rxQuality);
        return StringBuilderCache.release(sb);
    }

    public NetworkQualityStats(InternalNetworkQualityInfo internalNetworkQualityInfo) {
        this.uid = internalNetworkQualityInfo.uid;
        this.fractionLost = internalNetworkQualityInfo.fractionLost;
        this.rtt = internalNetworkQualityInfo.rtt;
        this.totalBandwidth = internalNetworkQualityInfo.totalBandwidth;
        this.txQuality = internalNetworkQualityInfo.txNetQuality;
        this.rxQuality = internalNetworkQualityInfo.rxNetQuality;
    }

    public NetworkQualityStats(String str, double d, int i, int i2, int i3, int i4) {
        this.uid = str;
        this.fractionLost = d;
        this.rtt = i;
        this.totalBandwidth = i2;
        this.txQuality = i3;
        this.rxQuality = i4;
    }
}
