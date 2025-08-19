package com.ss.android.ugc.aweme.teen.api.responsebean;

import X.C319630CYc;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SidebarTakeCashEntranceResponse extends BaseResponse {

    @SerializedName("data")
    public final C319630CYc a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SidebarTakeCashEntranceResponse) && Intrinsics.areEqual(this.a, ((SidebarTakeCashEntranceResponse) obj).a);
    }

    public final int hashCode() {
        C319630CYc c319630CYc = this.a;
        if (c319630CYc == null) {
            return 0;
        }
        return c319630CYc.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SidebarTakeCashEntranceResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C319630CYc LJJLIIIJLJLI() {
        return this.a;
    }

    public SidebarTakeCashEntranceResponse() {
        this(null);
    }

    public SidebarTakeCashEntranceResponse(C319630CYc c319630CYc) {
        this.a = c319630CYc;
    }
}
