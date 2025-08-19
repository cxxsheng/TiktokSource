package com.bytedance.android.shopping.anchorv3.matchpurchase.model;

import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.BaseInfo;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.CombinationComponent;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.ImageComponent;
import com.bytedance.android.shopping.threed.repository.dto.BuyButtonComponent;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class MatchPurchasePageComponentDTO implements Serializable {

    @SerializedName("base_info")
    public final BaseInfo baseInfo;

    @SerializedName("buy_button_component")
    public final BuyButtonComponent buyButtonComponent;

    @SerializedName("image_component")
    public final ImageComponent imageComponent;

    @SerializedName("product_items")
    public final List<CombinationComponent> productItems;

    @SerializedName("shop_component")
    public final ShopComponent shopComponent;

    public final BaseInfo getBaseInfo() {
        return this.baseInfo;
    }

    public final BuyButtonComponent getBuyButtonComponent() {
        return this.buyButtonComponent;
    }

    public final ImageComponent getImageComponent() {
        return this.imageComponent;
    }

    public final List<CombinationComponent> getProductItems() {
        return this.productItems;
    }

    public final ShopComponent getShopComponent() {
        return this.shopComponent;
    }
}
