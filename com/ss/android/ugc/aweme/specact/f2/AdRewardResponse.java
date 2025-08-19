package com.ss.android.ugc.aweme.specact.f2;

import X.C1GPZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AdRewardResponse extends BaseResponse {

    @SerializedName("data")
    public final C1GPZ a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AdRewardResponse) && Intrinsics.areEqual(this.a, ((AdRewardResponse) obj).a);
    }

    public final int hashCode() {
        C1GPZ c1gpz = this.a;
        if (c1gpz == null) {
            return 0;
        }
        return c1gpz.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdRewardResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1GPZ LJJLIIIJLJLI() {
        return this.a;
    }

    public AdRewardResponse() {
        this(null);
    }

    public AdRewardResponse(C1GPZ c1gpz) {
        this.a = c1gpz;
    }
}
