package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SubscribePrivilegeInfoResponse extends BaseResponse implements Serializable {

    @SerializedName("data")
    public final SubscribePrivilegeInfoData data;

    public final SubscribePrivilegeInfoResponse copy(SubscribePrivilegeInfoData subscribePrivilegeInfoData) {
        return new SubscribePrivilegeInfoResponse(subscribePrivilegeInfoData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SubscribePrivilegeInfoResponse) && Intrinsics.areEqual(this.data, ((SubscribePrivilegeInfoResponse) obj).data);
    }

    public int hashCode() {
        SubscribePrivilegeInfoData subscribePrivilegeInfoData = this.data;
        if (subscribePrivilegeInfoData == null) {
            return 0;
        }
        return subscribePrivilegeInfoData.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribePrivilegeInfoResponse(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SubscribePrivilegeInfoData getData() {
        return this.data;
    }

    public SubscribePrivilegeInfoResponse() {
        this(null);
    }

    public SubscribePrivilegeInfoResponse(SubscribePrivilegeInfoData subscribePrivilegeInfoData) {
        this.data = subscribePrivilegeInfoData;
    }
}
