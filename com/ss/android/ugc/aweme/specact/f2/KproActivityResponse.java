package com.ss.android.ugc.aweme.specact.f2;

import X.C1108820eqr;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class KproActivityResponse extends BaseResponse {

    @SerializedName("data")
    public final C1108820eqr a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KproActivityResponse) && Intrinsics.areEqual(this.a, ((KproActivityResponse) obj).a);
    }

    public final int hashCode() {
        C1108820eqr c1108820eqr = this.a;
        if (c1108820eqr == null) {
            return 0;
        }
        return c1108820eqr.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KproActivityResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1108820eqr LJJLIIIJLJLI() {
        return this.a;
    }

    public KproActivityResponse(C1108820eqr c1108820eqr) {
        this.a = c1108820eqr;
    }
}
