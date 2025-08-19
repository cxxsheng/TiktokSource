package com.ss.android.ugc.aweme.feed.quick.fragment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ClientParamsConfig {

    @SerializedName("height_ratio")
    public Float LIZ;

    @SerializedName("is_video_pause")
    public Boolean LIZIZ;

    @SerializedName("is_video_scale")
    public Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientParamsConfig)) {
            return false;
        }
        ClientParamsConfig clientParamsConfig = (ClientParamsConfig) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) clientParamsConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, clientParamsConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, clientParamsConfig.LIZJ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClientParamsConfig(heightRatio=");
        sb.append(this.LIZ);
        sb.append(", isVideoPause=");
        sb.append(this.LIZIZ);
        sb.append(", isVideoScale=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final Boolean isVideoPause() {
        return this.LIZIZ;
    }

    public final boolean LIZ() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    public ClientParamsConfig(Float f, Boolean bool, Boolean bool2) {
        this.LIZ = f;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
    }
}
