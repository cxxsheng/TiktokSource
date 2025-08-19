package com.ss.android.ugc.aweme.trends.collect;

import X.C367501Oc;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TrendsCollectEnhanceResponse extends BaseResponse {

    @SerializedName("data")
    public final C367501Oc a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TrendsCollectEnhanceResponse) && Intrinsics.areEqual(this.a, ((TrendsCollectEnhanceResponse) obj).a);
    }

    public final int hashCode() {
        C367501Oc c367501Oc = this.a;
        if (c367501Oc == null) {
            return 0;
        }
        return c367501Oc.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrendsCollectEnhanceResponse(dataBody=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C367501Oc LJJLIIIJLJLI() {
        return this.a;
    }

    public TrendsCollectEnhanceResponse() {
        this(null);
    }

    public TrendsCollectEnhanceResponse(C367501Oc c367501Oc) {
        this.a = c367501Oc;
    }
}
