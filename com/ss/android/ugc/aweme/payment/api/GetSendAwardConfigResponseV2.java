package com.ss.android.ugc.aweme.payment.api;

import X.C029D;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GetSendAwardConfigResponseV2 extends BaseResponse {

    @SerializedName("data")
    public C029D a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetSendAwardConfigResponseV2) && Intrinsics.areEqual(this.a, ((GetSendAwardConfigResponseV2) obj).a);
    }

    public final int hashCode() {
        C029D c029d = this.a;
        if (c029d == null) {
            return 0;
        }
        return c029d.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetSendAwardConfigResponseV2(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C029D LJJLIIIJLJLI() {
        return this.a;
    }

    public GetSendAwardConfigResponseV2() {
        this(null);
    }

    public GetSendAwardConfigResponseV2(C029D c029d) {
        this.a = c029d;
    }
}
