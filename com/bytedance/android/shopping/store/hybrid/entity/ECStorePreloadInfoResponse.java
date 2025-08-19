package com.bytedance.android.shopping.store.hybrid.entity;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public final class ECStorePreloadInfoResponse extends CommerceBaseResponse {

    @SerializedName("shop_info")
    public final PreLoadShopInfo shopInfo;

    @SerializedName("tab_info")
    public final TabInfoResponse tabInfo;

    public final PreLoadShopInfo getShopInfo() {
        return this.shopInfo;
    }

    public final TabInfoResponse getTabInfo() {
        return this.tabInfo;
    }
}
