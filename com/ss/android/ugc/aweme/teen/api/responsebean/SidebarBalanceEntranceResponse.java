package com.ss.android.ugc.aweme.teen.api.responsebean;

import X.C2061507ve;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SidebarBalanceEntranceResponse extends BaseResponse {

    @SerializedName("data")
    public final C2061507ve a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SidebarBalanceEntranceResponse) && Intrinsics.areEqual(this.a, ((SidebarBalanceEntranceResponse) obj).a);
    }

    public final int hashCode() {
        C2061507ve c2061507ve = this.a;
        if (c2061507ve == null) {
            return 0;
        }
        return c2061507ve.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SidebarBalanceEntranceResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2061507ve LJJLIIIJLJLI() {
        return this.a;
    }

    public SidebarBalanceEntranceResponse() {
        this(null);
    }

    public SidebarBalanceEntranceResponse(C2061507ve c2061507ve) {
        this.a = c2061507ve;
    }
}
