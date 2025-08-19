package com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SubscribeManageResponse extends BaseResponse {

    @SerializedName("service_account_list")
    public List<ServiceAccount> a;

    @SerializedName("service_account_list_third_party")
    public List<ServiceAccount> b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscribeManageResponse)) {
            return false;
        }
        SubscribeManageResponse subscribeManageResponse = (SubscribeManageResponse) obj;
        return Intrinsics.areEqual(this.a, subscribeManageResponse.a) && Intrinsics.areEqual(this.b, subscribeManageResponse.b);
    }

    public final int hashCode() {
        List<ServiceAccount> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ServiceAccount> list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeManageResponse(serviceAccountList=");
        sb.append(this.a);
        sb.append(", serviceAccountListThirdParty=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ServiceAccount> LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<ServiceAccount> LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public SubscribeManageResponse() {
        this(null, null);
    }

    public SubscribeManageResponse(List<ServiceAccount> list, List<ServiceAccount> list2) {
        this.a = list;
        this.b = list2;
    }
}
