package com.bytedance.android.livesdk.livecommerce.promotionlist.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class LivePromotionListABConfig implements Serializable {

    @SerializedName("show_cart_num")
    public final Integer addCartOpt;

    @SerializedName("add_cart_toast_order")
    public final int addCartToastOrder;

    @SerializedName("header_store_merge")
    public final int headerStoreMerge;

    @SerializedName("list_product_card_style")
    public final int listProductCardStyle;

    @SerializedName("lite_list_style")
    public final Integer liteListStyle;

    @SerializedName("shortened_buy_now_button")
    public final int shortenedBuyNowButton;

    @SerializedName("show_author_connect")
    public final int showAuthorConnect;

    @SerializedName("store_merge_slide_zone")
    public final int storeMergeSlideZone;

    @SerializedName("store_schema")
    public final String storeSchema;

    public final Integer getAddCartOpt() {
        return this.addCartOpt;
    }

    public final int getAddCartToastOrder() {
        return this.addCartToastOrder;
    }

    public final int getHeaderStoreMerge() {
        return this.headerStoreMerge;
    }

    public final int getListProductCardStyle() {
        return this.listProductCardStyle;
    }

    public final Integer getLiteListStyle() {
        return this.liteListStyle;
    }

    public final int getShortenedBuyNowButton() {
        return this.shortenedBuyNowButton;
    }

    public final int getShowAuthorConnect() {
        return this.showAuthorConnect;
    }

    public final int getStoreMergeSlideZone() {
        return this.storeMergeSlideZone;
    }

    public final String getStoreSchema() {
        return this.storeSchema;
    }
}
