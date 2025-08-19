package com.ss.android.ugc.aweme.im.service.netapi;

import X.C2060207vR;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BatchResourceUrlResponse extends BaseResponse {

    @SerializedName("data")
    public final C2060207vR a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BatchResourceUrlResponse) && Intrinsics.areEqual(this.a, ((BatchResourceUrlResponse) obj).a);
    }

    public final int hashCode() {
        C2060207vR c2060207vR = this.a;
        if (c2060207vR == null) {
            return 0;
        }
        return c2060207vR.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchResourceUrlResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2060207vR LJJLIIIJLJLI() {
        return this.a;
    }

    public BatchResourceUrlResponse() {
        this(null);
    }

    public BatchResourceUrlResponse(C2060207vR c2060207vR) {
        this.a = c2060207vR;
    }
}
