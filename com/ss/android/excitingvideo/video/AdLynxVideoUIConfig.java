package com.ss.android.excitingvideo.video;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AdLynxVideoUIConfig {

    @SerializedName("video_loading_view_type")
    public final int LIZ;

    @SerializedName("enable_delivered_cover_url")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdLynxVideoUIConfig)) {
            return false;
        }
        AdLynxVideoUIConfig adLynxVideoUIConfig = (AdLynxVideoUIConfig) obj;
        return this.LIZ == adLynxVideoUIConfig.LIZ && Intrinsics.areEqual(this.LIZIZ, adLynxVideoUIConfig.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Boolean bool = this.LIZIZ;
        return i + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdLynxVideoUIConfig(videoLoadingViewType=");
        sb.append(this.LIZ);
        sb.append(", enableDeliveredCoverUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getEnableDeliveredCoverUrl() {
        return this.LIZIZ;
    }

    public final int getVideoLoadingViewType() {
        return this.LIZ;
    }

    public AdLynxVideoUIConfig() {
        this(0, Boolean.FALSE);
    }

    public AdLynxVideoUIConfig(int i, Boolean bool) {
        this.LIZ = i;
        this.LIZIZ = bool;
    }
}
