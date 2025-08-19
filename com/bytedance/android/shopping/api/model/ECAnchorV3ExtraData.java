package com.bytedance.android.shopping.api.model;

import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ECAnchorV3ExtraData implements Serializable {
    public String promotionLogId;
    public final String shopId;
    public final boolean showInternalFeedProduct;
    public final Long startPageTimestamp;

    public final String getPromotionLogId() {
        return this.promotionLogId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final boolean getShowInternalFeedProduct() {
        return this.showInternalFeedProduct;
    }

    public final Long getStartPageTimestamp() {
        return this.startPageTimestamp;
    }

    public ECAnchorV3ExtraData() {
        this(null, false, null, null);
    }

    public final void setPromotionLogId(String str) {
        this.promotionLogId = str;
    }

    public ECAnchorV3ExtraData(Long l, boolean z, String str, String str2) {
        this.startPageTimestamp = l;
        this.showInternalFeedProduct = z;
        this.promotionLogId = str;
        this.shopId = str2;
    }
}
