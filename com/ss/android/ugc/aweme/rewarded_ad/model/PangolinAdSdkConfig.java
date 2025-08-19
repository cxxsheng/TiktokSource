package com.ss.android.ugc.aweme.rewarded_ad.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PangolinAdSdkConfig {

    @SerializedName("ab_vid")
    public final List<Integer> LIZ;

    @SerializedName("can_use_phone_state")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PangolinAdSdkConfig)) {
            return false;
        }
        PangolinAdSdkConfig pangolinAdSdkConfig = (PangolinAdSdkConfig) obj;
        return Intrinsics.areEqual(this.LIZ, pangolinAdSdkConfig.LIZ) && this.LIZIZ == pangolinAdSdkConfig.LIZIZ;
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PangolinAdSdkConfig(abVid=");
        sb.append(this.LIZ);
        sb.append(", canUsePhoneState=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> getAbVid() {
        return this.LIZ;
    }

    public PangolinAdSdkConfig() {
        this(null, false);
    }

    public PangolinAdSdkConfig(List<Integer> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
