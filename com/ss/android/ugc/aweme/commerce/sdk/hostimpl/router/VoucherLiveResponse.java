package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.router;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VoucherLiveResponse extends BaseResponse {

    @SerializedName("schema")
    public final String a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VoucherLiveResponse) && Intrinsics.areEqual(this.a, ((VoucherLiveResponse) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoucherLiveResponse(schema=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSchema() {
        return this.a;
    }

    public VoucherLiveResponse() {
        this(null);
    }

    public VoucherLiveResponse(String str) {
        this.a = str;
    }
}
