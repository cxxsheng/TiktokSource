package com.bytedance.bdp.serviceapi.hostimpl.rtc;

import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpNetworkQualityStats {
    public final double lossRatio;
    public final int rtt;
    public final int rxQuality;
    public final int totalBandwidth;
    public final int txQuality;
    public final String uid;

    public final BdpNetworkQualityStats copy(String uid, double d, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return new BdpNetworkQualityStats(uid, d, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BdpNetworkQualityStats)) {
            return false;
        }
        BdpNetworkQualityStats bdpNetworkQualityStats = (BdpNetworkQualityStats) obj;
        return Intrinsics.areEqual(this.uid, bdpNetworkQualityStats.uid) && Double.compare(this.lossRatio, bdpNetworkQualityStats.lossRatio) == 0 && this.rtt == bdpNetworkQualityStats.rtt && this.totalBandwidth == bdpNetworkQualityStats.totalBandwidth && this.txQuality == bdpNetworkQualityStats.txQuality && this.rxQuality == bdpNetworkQualityStats.rxQuality;
    }

    public int hashCode() {
        int iHashCode = this.uid.hashCode() * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.lossRatio);
        return ((((((((iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.rtt) * 31) + this.totalBandwidth) * 31) + this.txQuality) * 31) + this.rxQuality;
    }

    public final double getLossRatio() {
        return this.lossRatio;
    }

    public final int getRtt() {
        return this.rtt;
    }

    public final int getRxQuality() {
        return this.rxQuality;
    }

    public final int getTotalBandwidth() {
        return this.totalBandwidth;
    }

    public final int getTxQuality() {
        return this.txQuality;
    }

    public final String getUid() {
        return this.uid;
    }

    public final JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.Companion companion = JsonUtils.Companion;
        companion.safePutObj(jSONObject, "uid", this.uid);
        companion.safePutObj(jSONObject, "lossRatio", Double.valueOf(this.lossRatio));
        companion.safePutObj(jSONObject, "rtt", Integer.valueOf(this.rtt));
        companion.safePutObj(jSONObject, "totalBandwidth", Integer.valueOf(this.totalBandwidth));
        companion.safePutObj(jSONObject, "txQuality", Integer.valueOf(this.txQuality));
        companion.safePutObj(jSONObject, "rxQuality", Integer.valueOf(this.rxQuality));
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpNetworkQualityStats{uid=");
        sb.append(this.uid);
        sb.append(", lossRatio:");
        sb.append(this.lossRatio);
        sb.append(", rtt=");
        sb.append(this.rtt);
        sb.append(", totalBandwidth:");
        sb.append(this.totalBandwidth);
        sb.append(", txQuality:");
        sb.append(this.txQuality);
        sb.append(", rxQuality:");
        sb.append(this.rxQuality);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BdpNetworkQualityStats(String uid, double d, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.uid = uid;
        this.lossRatio = d;
        this.rtt = i;
        this.totalBandwidth = i2;
        this.txQuality = i3;
        this.rxQuality = i4;
    }
}
