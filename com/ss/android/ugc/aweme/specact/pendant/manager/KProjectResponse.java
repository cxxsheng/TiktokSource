package com.ss.android.ugc.aweme.specact.pendant.manager;

import X.C366601Nt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class KProjectResponse extends BaseResponse {

    @SerializedName("err_no")
    public final Integer a;

    @SerializedName("err_tips")
    public final String b;

    @SerializedName("data")
    public final C366601Nt c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KProjectResponse)) {
            return false;
        }
        KProjectResponse kProjectResponse = (KProjectResponse) obj;
        return Intrinsics.areEqual(this.a, kProjectResponse.a) && Intrinsics.areEqual(this.b, kProjectResponse.b) && Intrinsics.areEqual(this.c, kProjectResponse.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C366601Nt c366601Nt = this.c;
        return iHashCode2 + (c366601Nt != null ? c366601Nt.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KProjectResponse(errorNo=");
        sb.append(this.a);
        sb.append(", errorTips=");
        sb.append(this.b);
        sb.append(", data=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public KProjectResponse(Integer num, String str, C366601Nt c366601Nt) {
        this.a = num;
        this.b = str;
        this.c = c366601Nt;
    }
}
