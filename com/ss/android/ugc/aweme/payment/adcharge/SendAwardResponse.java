package com.ss.android.ugc.aweme.payment.adcharge;

import X.C1023250ccq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SendAwardResponse extends BaseResponse {

    @SerializedName("data")
    public C1023250ccq a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SendAwardResponse) && Intrinsics.areEqual(this.a, ((SendAwardResponse) obj).a);
    }

    public final int hashCode() {
        C1023250ccq c1023250ccq = this.a;
        if (c1023250ccq == null) {
            return 0;
        }
        return c1023250ccq.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendAwardResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1023250ccq LJJLIIIJLJLI() {
        return this.a;
    }

    public SendAwardResponse() {
        this(null);
    }

    public SendAwardResponse(C1023250ccq c1023250ccq) {
        this.a = c1023250ccq;
    }
}
