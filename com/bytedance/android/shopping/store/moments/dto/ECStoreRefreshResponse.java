package com.bytedance.android.shopping.store.moments.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public final class ECStoreRefreshResponse extends CommerceBaseResponse {

    @SerializedName("access_time")
    public final long accessTime;

    public final long getAccessTime() {
        return this.accessTime;
    }
}
