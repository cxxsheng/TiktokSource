package com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class WatchBallMatchResponse extends BaseResponse {

    @SerializedName("schema")
    public final String a;

    @SerializedName("ext")
    public final Map<String, String> b;

    @SerializedName(PushMessageHelper.ERROR_MESSAGE)
    public final String c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WatchBallMatchResponse)) {
            return false;
        }
        WatchBallMatchResponse watchBallMatchResponse = (WatchBallMatchResponse) obj;
        return Intrinsics.areEqual(this.a, watchBallMatchResponse.a) && Intrinsics.areEqual(this.b, watchBallMatchResponse.b) && Intrinsics.areEqual(this.c, watchBallMatchResponse.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WatchBallMatchResponse(schema=");
        sb.append(this.a);
        sb.append(", ext=");
        sb.append(this.b);
        sb.append(", errorMessage=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.c;
    }

    public final Map<String, String> LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final String getSchema() {
        return this.a;
    }

    public WatchBallMatchResponse() {
        this("", null, "");
    }

    public WatchBallMatchResponse(String str, Map<String, String> map, String str2) {
        this.a = str;
        this.b = map;
        this.c = str2;
    }
}
