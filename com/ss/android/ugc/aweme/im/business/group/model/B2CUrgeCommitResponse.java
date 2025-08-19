package com.ss.android.ugc.aweme.im.business.group.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class B2CUrgeCommitResponse extends BaseResponse {

    @SerializedName("replace_notice_text")
    public final String a;

    @SerializedName("replace_notice_awe_type")
    public final Integer b;

    @SerializedName("need_guide")
    public final Boolean c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2CUrgeCommitResponse)) {
            return false;
        }
        B2CUrgeCommitResponse b2CUrgeCommitResponse = (B2CUrgeCommitResponse) obj;
        return Intrinsics.areEqual(this.a, b2CUrgeCommitResponse.a) && Intrinsics.areEqual(this.b, b2CUrgeCommitResponse.b) && Intrinsics.areEqual(this.c, b2CUrgeCommitResponse.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.c;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("B2CUrgeCommitResponse(replaceNoticeText=");
        sb.append(this.a);
        sb.append(", replaceNoticeAweType=");
        sb.append(this.b);
        sb.append(", needGuide=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LJJLIIIJLJLI() {
        return this.c;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final String LJJLIIJ() {
        return this.a;
    }

    public B2CUrgeCommitResponse() {
        this(null, null, null);
    }

    public B2CUrgeCommitResponse(String str, Integer num, Boolean bool) {
        this.a = str;
        this.b = num;
        this.c = bool;
    }
}
