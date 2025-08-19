package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class PromotionReInShopProductStruct implements Serializable {
    public ImageMonitorMeta imageMonitorMeta;

    @SerializedName("images")
    public final List<ECUrlModel> images;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("sales")
    public Long sales;

    @SerializedName("shop_id")
    public final Integer shopId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final ImageMonitorMeta getImageMonitorMeta() {
        return this.imageMonitorMeta;
    }

    public final List<ECUrlModel> getImages() {
        return this.images;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Long getSales() {
        return this.sales;
    }

    public final Integer getShopId() {
        return this.shopId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setImageMonitorMeta(ImageMonitorMeta imageMonitorMeta) {
        this.imageMonitorMeta = imageMonitorMeta;
    }

    public final void setSales(Long l) {
        this.sales = l;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
