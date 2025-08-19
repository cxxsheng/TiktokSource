package com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SubscribeManageDetailResponse extends BaseResponse {

    @SerializedName("service_account")
    public ServiceAccount a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SubscribeManageDetailResponse) && Intrinsics.areEqual(this.a, ((SubscribeManageDetailResponse) obj).a);
    }

    public final int hashCode() {
        ServiceAccount serviceAccount = this.a;
        if (serviceAccount == null) {
            return 0;
        }
        return serviceAccount.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeManageDetailResponse(serviceAccount=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ServiceAccount LJJLIIIJLJLI() {
        return this.a;
    }

    public SubscribeManageDetailResponse() {
        this(null);
    }

    public SubscribeManageDetailResponse(ServiceAccount serviceAccount) {
        this.a = serviceAccount;
    }
}
