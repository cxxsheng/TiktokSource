package com.ss.android.ugc.aweme.miniapp.bdp.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class VideoPreCheckRequest {

    @SerializedName("host_id")
    public final Integer LIZ;

    @SerializedName(Constants.APP_ID)
    public final String LIZIZ;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoPreCheckRequest)) {
            return false;
        }
        VideoPreCheckRequest videoPreCheckRequest = (VideoPreCheckRequest) obj;
        return Intrinsics.areEqual(this.LIZ, videoPreCheckRequest.LIZ) && Intrinsics.areEqual(this.LIZIZ, videoPreCheckRequest.LIZIZ) && Intrinsics.areEqual(this.LIZJ, videoPreCheckRequest.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPreCheckRequest(hostId=");
        sb.append(this.LIZ);
        sb.append(", appId=");
        sb.append(this.LIZIZ);
        sb.append(", path=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public VideoPreCheckRequest() {
        this(null, null, null);
    }

    public VideoPreCheckRequest(Integer num, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
