package com.ss.android.ugc.aweme.profile.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AuditExtraInfoResponse extends BaseResponse {

    @SerializedName("image_list")
    public final List<Object> a;

    @SerializedName("guide_description")
    public final String b;

    @SerializedName("tips")
    public final String c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuditExtraInfoResponse)) {
            return false;
        }
        AuditExtraInfoResponse auditExtraInfoResponse = (AuditExtraInfoResponse) obj;
        return Intrinsics.areEqual(this.a, auditExtraInfoResponse.a) && Intrinsics.areEqual(this.b, auditExtraInfoResponse.b) && Intrinsics.areEqual(this.c, auditExtraInfoResponse.c);
    }

    public final int hashCode() {
        List<Object> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuditExtraInfoResponse(imageList=");
        sb.append(this.a);
        sb.append(", guideDescription=");
        sb.append(this.b);
        sb.append(", tips=");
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

    public AuditExtraInfoResponse(List<Object> list, String str, String str2) {
        this.a = list;
        this.b = str;
        this.c = str2;
    }
}
