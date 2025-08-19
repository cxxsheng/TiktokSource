package com.bytedance.android.shopping.model;

import X.C342220DMz;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class FeedCardProduct implements Serializable {
    public static final C342220DMz Companion = new Object() { // from class: X.0DMz
    };
    public static final long serialVersionUID = -23;

    @SerializedName("cover_tag")
    public final String coverTag;

    @SerializedName("discount_content")
    public final String discountContent;

    @SerializedName("icon_name")
    public final String iconName;

    @SerializedName("id")
    public final String id;

    @SerializedName("is_current_in_live")
    public final Boolean isCurrentInLive;

    @SerializedName("promotion_info")
    public PromotionProductStruct product;

    @SerializedName("rec_reason")
    public final FeedCardRecReason recReason;

    @SerializedName("recommend_info")
    public String recommendInfo;

    public final String getCoverTag() {
        return this.coverTag;
    }

    public final String getDiscountContent() {
        return this.discountContent;
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final String getId() {
        return this.id;
    }

    public final PromotionProductStruct getProduct() {
        return this.product;
    }

    public final FeedCardRecReason getRecReason() {
        return this.recReason;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final Boolean isCurrentInLive() {
        return this.isCurrentInLive;
    }

    public final void setProduct(PromotionProductStruct promotionProductStruct) {
        this.product = promotionProductStruct;
    }

    public final void setRecommendInfo(String str) {
        this.recommendInfo = str;
    }
}
