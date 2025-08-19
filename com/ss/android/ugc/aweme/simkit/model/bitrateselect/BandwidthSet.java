package com.ss.android.ugc.aweme.simkit.model.bitrateselect;

import X.InterfaceC20043413Nt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes4.dex */
public class BandwidthSet implements InterfaceC20043413Nt {

    @SerializedName("bitrate")
    public double bitRate;

    @SerializedName("speed")
    public double speed;

    @Override // X.InterfaceC20043413Nt
    public double getBitrate() {
        return this.bitRate;
    }

    @Override // X.InterfaceC20043413Nt
    public double getSpeed() {
        return this.speed;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BandwidthSet{speed=");
        sb.append(this.speed);
        sb.append(", bitRate=");
        sb.append(this.bitRate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBitRate(long j) {
        this.bitRate = j;
    }

    public void setSpeed(int i) {
        this.speed = i;
    }
}
