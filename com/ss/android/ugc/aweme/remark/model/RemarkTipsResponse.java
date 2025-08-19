package com.ss.android.ugc.aweme.remark.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RemarkTipsResponse extends BaseResponse {

    @SerializedName("mkey")
    public final String a;

    @SerializedName("greeting")
    public final String b;

    @SerializedName("mate_apply_msg")
    public final String c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemarkTipsResponse)) {
            return false;
        }
        RemarkTipsResponse remarkTipsResponse = (RemarkTipsResponse) obj;
        return Intrinsics.areEqual(this.a, remarkTipsResponse.a) && Intrinsics.areEqual(this.b, remarkTipsResponse.b) && Intrinsics.areEqual(this.c, remarkTipsResponse.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemarkTipsResponse(mkey=");
        sb.append(this.a);
        sb.append(", greeting=");
        sb.append(this.b);
        sb.append(", mateApplyMsg=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final String getMkey() {
        return this.a;
    }

    public RemarkTipsResponse() {
        this("", "", "");
    }

    public RemarkTipsResponse(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
