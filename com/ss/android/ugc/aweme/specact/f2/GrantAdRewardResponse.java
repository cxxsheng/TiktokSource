package com.ss.android.ugc.aweme.specact.f2;

import X.C19909412oL;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class GrantAdRewardResponse extends BaseResponse {

    @SerializedName("data")
    public final C19909412oL a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GrantAdRewardResponse) && Intrinsics.areEqual(this.a, ((GrantAdRewardResponse) obj).a);
    }

    public final int hashCode() {
        C19909412oL c19909412oL = this.a;
        if (c19909412oL == null) {
            return 0;
        }
        return c19909412oL.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrantAdRewardResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19909412oL LJJLIIIJLJLI() {
        return this.a;
    }

    public GrantAdRewardResponse() {
        this(null);
    }

    public GrantAdRewardResponse(C19909412oL c19909412oL) {
        this.a = c19909412oL;
    }
}
