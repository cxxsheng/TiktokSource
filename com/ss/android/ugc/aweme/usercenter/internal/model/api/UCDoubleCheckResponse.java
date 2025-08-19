package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import X.C379500EnZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UCDoubleCheckResponse extends BaseResponse {

    @SerializedName("check_results")
    public final List<C379500EnZ> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UCDoubleCheckResponse) && Intrinsics.areEqual(this.a, ((UCDoubleCheckResponse) obj).a);
    }

    public final int hashCode() {
        List<C379500EnZ> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UCDoubleCheckResponse(checkResults=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C379500EnZ> LJJLIIIJLJLI() {
        return this.a;
    }

    public UCDoubleCheckResponse(List<C379500EnZ> list) {
        this.a = list;
    }
}
