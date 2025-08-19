package com.bytedance.android.shopping.anchorv4.dto.business;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public class ShopGuideInfoResponse implements Serializable {

    @SerializedName("is_shop_guide")
    public final boolean isShopGuide;

    @SerializedName("shop_guide_id")
    public final String shopGuideId;

    public final String getShopGuideId() {
        return this.shopGuideId;
    }

    public final boolean isShopGuide() {
        return this.isShopGuide;
    }

    public ShopGuideInfoResponse() {
        this(false, null);
    }

    public ShopGuideInfoResponse(boolean z, String str) {
        this.isShopGuide = z;
        this.shopGuideId = str;
    }
}
