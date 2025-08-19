package com.ss.android.ugc.aweme.scanredirect;

import X.C1350110l82;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LifeServiceScanRedirectResponse extends BaseResponse {

    @SerializedName("event_type")
    public final Integer a;

    @SerializedName("toast_content")
    public final String b;

    @SerializedName("result_schema")
    public final String c;

    @SerializedName("alert_info")
    public final C1350110l82 d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeServiceScanRedirectResponse)) {
            return false;
        }
        LifeServiceScanRedirectResponse lifeServiceScanRedirectResponse = (LifeServiceScanRedirectResponse) obj;
        return Intrinsics.areEqual(this.a, lifeServiceScanRedirectResponse.a) && Intrinsics.areEqual(this.b, lifeServiceScanRedirectResponse.b) && Intrinsics.areEqual(this.c, lifeServiceScanRedirectResponse.c) && Intrinsics.areEqual(this.d, lifeServiceScanRedirectResponse.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1350110l82 c1350110l82 = this.d;
        return iHashCode3 + (c1350110l82 != null ? c1350110l82.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeServiceScanRedirectResponse(eventType=");
        sb.append(this.a);
        sb.append(", toastContent=");
        sb.append(this.b);
        sb.append(", resultSchema=");
        sb.append(this.c);
        sb.append(", alertInfo=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1350110l82 LJJLIIIJLJLI() {
        return this.d;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final String LJJLIIJ() {
        return this.c;
    }

    public final String LJJLJ() {
        return this.b;
    }

    public LifeServiceScanRedirectResponse() {
        this(0, null, null, null);
    }

    public LifeServiceScanRedirectResponse(Integer num, String str, String str2, C1350110l82 c1350110l82) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = c1350110l82;
    }
}
