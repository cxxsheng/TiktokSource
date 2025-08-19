package com.ss.android.ugc.aweme.miniapp.bdp.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VideoPreCheckResponse {

    @SerializedName("is_not_allow")
    public final boolean LIZ;

    @SerializedName("resource_type")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoPreCheckResponse)) {
            return false;
        }
        VideoPreCheckResponse videoPreCheckResponse = (VideoPreCheckResponse) obj;
        return this.LIZ == videoPreCheckResponse.LIZ && Intrinsics.areEqual(this.LIZIZ, videoPreCheckResponse.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPreCheckResponse(isNotAllow=");
        sb.append(this.LIZ);
        sb.append(", resourceType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public VideoPreCheckResponse() {
        this(true, null);
    }

    public VideoPreCheckResponse(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
