package com.ss.android.ugc.aweme.api.commonsubscribe.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SubscribeGetResponse extends BaseResponse {

    @SerializedName("service_account_list")
    public List<ServiceAccount> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SubscribeGetResponse) && Intrinsics.areEqual(this.a, ((SubscribeGetResponse) obj).a);
    }

    public final int hashCode() {
        List<ServiceAccount> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeGetResponse(serviceAccountList=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ServiceAccount> LJJLIIIJLJLI() {
        return this.a;
    }

    public SubscribeGetResponse() {
        this(null);
    }

    public SubscribeGetResponse(List<ServiceAccount> list) {
        this.a = list;
    }
}
