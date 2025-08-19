package com.ss.android.ugc.aweme.payment.api;

import X.C01MM;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PrivilegeQueryResponse extends BaseResponse {

    @SerializedName("data")
    public C01MM a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PrivilegeQueryResponse) && Intrinsics.areEqual(this.a, ((PrivilegeQueryResponse) obj).a);
    }

    public final int hashCode() {
        C01MM c01mm = this.a;
        if (c01mm == null) {
            return 0;
        }
        return c01mm.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivilegeQueryResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C01MM LJJLIIIJLJLI() {
        return this.a;
    }

    public PrivilegeQueryResponse() {
        this(null);
    }

    public PrivilegeQueryResponse(C01MM c01mm) {
        this.a = c01mm;
    }
}
