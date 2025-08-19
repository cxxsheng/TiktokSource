package com.bytedance.android.shopping.feed.model;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class CartNumResponse extends CommerceBaseResponse {

    @SerializedName("data")
    public final CartNumData data;

    public final CartNumData getData() {
        return this.data;
    }
}
