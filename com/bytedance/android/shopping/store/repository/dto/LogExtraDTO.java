package com.bytedance.android.shopping.store.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class LogExtraDTO implements Serializable {

    @SerializedName("author_id")
    public final String authorId;

    @SerializedName("shop_id")
    public final String shopId;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getShopId() {
        return this.shopId;
    }
}
