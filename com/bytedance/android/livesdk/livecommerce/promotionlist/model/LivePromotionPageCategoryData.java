package com.bytedance.android.livesdk.livecommerce.promotionlist.model;

import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes48.dex */
public final class LivePromotionPageCategoryData implements Serializable {

    @SerializedName("categories")
    public List<PromotionCategory> categories;

    @SerializedName("show_category_product_count")
    public final int showCategoryProductCount = 4;

    public final List<PromotionCategory> getCategories() {
        return this.categories;
    }

    public final int getShowCategoryProductCount() {
        return this.showCategoryProductCount;
    }

    public final void setCategories(List<PromotionCategory> list) {
        this.categories = list;
    }
}
