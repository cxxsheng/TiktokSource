package com.bytedance.android.shopping.store.hybrid.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class PreLoadShopInfo implements Serializable {

    @SerializedName("shop_type")
    public final Integer shopType = 0;

    public final Integer getShopType() {
        return this.shopType;
    }
}
