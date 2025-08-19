package com.ss.android.ugc.aweme.apibean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class StarAnchorInfoResponse extends BaseResponse {

    @SerializedName("auto_bind_basic_check")
    public final Integer a;

    @SerializedName("song_lite_info")
    public final SongLiteInfo b;

    @SerializedName("user_level")
    public final String c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StarAnchorInfoResponse)) {
            return false;
        }
        StarAnchorInfoResponse starAnchorInfoResponse = (StarAnchorInfoResponse) obj;
        return Intrinsics.areEqual(this.a, starAnchorInfoResponse.a) && Intrinsics.areEqual(this.b, starAnchorInfoResponse.b) && Intrinsics.areEqual(this.c, starAnchorInfoResponse.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        SongLiteInfo songLiteInfo = this.b;
        int iHashCode2 = (iHashCode + (songLiteInfo == null ? 0 : songLiteInfo.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StarAnchorInfoResponse(checkResult=");
        sb.append(this.a);
        sb.append(", songLiteInfo=");
        sb.append(this.b);
        sb.append(", userLevel=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCheckResult() {
        return this.a;
    }

    public final SongLiteInfo getSongLiteInfo() {
        return this.b;
    }

    public final String getUserLevel() {
        return this.c;
    }

    public StarAnchorInfoResponse(Integer num, SongLiteInfo songLiteInfo, String str) {
        this.a = num;
        this.b = songLiteInfo;
        this.c = str;
    }
}
