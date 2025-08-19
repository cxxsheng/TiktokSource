package com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePop;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SubscribePopResponse extends BaseResponse {

    @SerializedName("common_subscribe_pops")
    public SubscribePop a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SubscribePopResponse) && Intrinsics.areEqual(this.a, ((SubscribePopResponse) obj).a);
    }

    public final int hashCode() {
        SubscribePop subscribePop = this.a;
        if (subscribePop == null) {
            return 0;
        }
        return subscribePop.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribePopResponse(commonSubscribePops=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SubscribePop LJJLIIIJLJLI() {
        return this.a;
    }

    public SubscribePopResponse() {
        this(null);
    }

    public SubscribePopResponse(SubscribePop subscribePop) {
        this.a = subscribePop;
    }
}
