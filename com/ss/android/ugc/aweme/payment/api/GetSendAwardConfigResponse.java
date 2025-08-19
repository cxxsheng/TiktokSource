package com.ss.android.ugc.aweme.payment.api;

import X.C029B;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GetSendAwardConfigResponse extends BaseResponse {

    @SerializedName("data")
    public C029B a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetSendAwardConfigResponse) && Intrinsics.areEqual(this.a, ((GetSendAwardConfigResponse) obj).a);
    }

    public final int hashCode() {
        C029B c029b = this.a;
        if (c029b == null) {
            return 0;
        }
        return c029b.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetSendAwardConfigResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C029B LJJLIIIJLJLI() {
        return this.a;
    }

    public GetSendAwardConfigResponse() {
        this(null);
    }

    public GetSendAwardConfigResponse(C029B c029b) {
        this.a = c029b;
    }
}
