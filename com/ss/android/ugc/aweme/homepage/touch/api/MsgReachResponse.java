package com.ss.android.ugc.aweme.homepage.touch.api;

import X.C967130bAK;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MsgReachResponse extends BaseResponse {

    @SerializedName("data")
    public final C967130bAK a;

    @SerializedName("log_id")
    public final String b;

    @SerializedName("now")
    public final Long c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgReachResponse)) {
            return false;
        }
        MsgReachResponse msgReachResponse = (MsgReachResponse) obj;
        return Intrinsics.areEqual(this.a, msgReachResponse.a) && Intrinsics.areEqual(this.b, msgReachResponse.b) && Intrinsics.areEqual(this.c, msgReachResponse.c);
    }

    public final int hashCode() {
        C967130bAK c967130bAK = this.a;
        int iHashCode = (c967130bAK == null ? 0 : c967130bAK.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachResponse(data=");
        sb.append(this.a);
        sb.append(", logId=");
        sb.append(this.b);
        sb.append(", now=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C967130bAK LJJLIIIJLJLI() {
        return this.a;
    }

    public final Long LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final String getLogId() {
        return this.b;
    }

    public MsgReachResponse() {
        this(null, null, null);
    }

    public MsgReachResponse(C967130bAK c967130bAK, String str, Long l) {
        this.a = c967130bAK;
        this.b = str;
        this.c = l;
    }
}
