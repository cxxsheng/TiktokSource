package com.ss.android.ugc.aweme.simkit.model.bitrateselect;

import X.C13O0;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public class GearSet implements C13O0 {

    @SerializedName("bit_rate")
    public int bitRate;

    @SerializedName("network_lower")
    public int networkLower;

    @SerializedName("network_upper")
    public int networkUpper;

    @Override // X.C13O0
    public int getBitRate() {
        return this.bitRate;
    }

    @Override // X.C13O0
    public int getNetworkLower() {
        return this.networkLower;
    }

    @Override // X.C13O0
    public int getNetworkUpper() {
        return this.networkUpper;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GearSet{networkUpper=");
        sb.append(this.networkUpper);
        sb.append(", networkLower=");
        sb.append(this.networkLower);
        sb.append(", bitRate=");
        sb.append(this.bitRate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBitRate(int i) {
        this.bitRate = i;
    }

    public void setNetworkLower(int i) {
        this.networkLower = i;
    }

    public void setNetworkUpper(int i) {
        this.networkUpper = i;
    }
}
