package com.ss.android.ugc.aweme.poi.profile.craftsman;

import X.C1518205qD;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CraftsmanScanRedirectResponse extends BaseResponse {

    @SerializedName("toast_content")
    public final String a;

    @SerializedName("result_schema")
    public final String b;

    @SerializedName("alert_info")
    public final C1518205qD c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CraftsmanScanRedirectResponse)) {
            return false;
        }
        CraftsmanScanRedirectResponse craftsmanScanRedirectResponse = (CraftsmanScanRedirectResponse) obj;
        return Intrinsics.areEqual(this.a, craftsmanScanRedirectResponse.a) && Intrinsics.areEqual(this.b, craftsmanScanRedirectResponse.b) && Intrinsics.areEqual(this.c, craftsmanScanRedirectResponse.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1518205qD c1518205qD = this.c;
        return iHashCode2 + (c1518205qD != null ? c1518205qD.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CraftsmanScanRedirectResponse(toastContent=");
        sb.append(this.a);
        sb.append(", resultSchema=");
        sb.append(this.b);
        sb.append(", alertInfo=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public CraftsmanScanRedirectResponse() {
        this(null, null, null);
    }

    public CraftsmanScanRedirectResponse(String str, String str2, C1518205qD c1518205qD) {
        this.a = str;
        this.b = str2;
        this.c = c1518205qD;
    }
}
