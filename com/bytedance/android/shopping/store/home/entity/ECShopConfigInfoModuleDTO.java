package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.store.common.floatelement.StoreCartEntryConfig;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECShopConfigInfoModuleDTO implements Serializable {

    @SerializedName("cart_entry_info")
    public StoreCartEntryConfig cartEntryConfig;

    @SerializedName("service_entry")
    public String customServiceEntry;

    @SerializedName("service_entry_info")
    public ServiceEntryInfo customServiceEntryInfo;

    @SerializedName("show_search")
    public boolean displaySearch;

    @SerializedName("product_shop_entry")
    public boolean displayShopWindowEntry;

    @SerializedName("hide_live_info")
    public Boolean hideLiveInfo;

    @SerializedName("hide_detail_entry")
    public boolean hideStoreDetailEntry;

    @SerializedName("more_entrances")
    public MoreEntryInfo moreEntryInfo;

    @SerializedName("order_url")
    public String orderUrl;

    @SerializedName("product_count")
    public Integer productCount;

    @SerializedName("redirect_schema")
    public String redirectSchema;

    @SerializedName("redpacket_entrance")
    public String redpacketEntrance;

    @SerializedName("search_hint")
    public String searchHint;

    @SerializedName("shop_product_count")
    public Integer shopWindowProductCount;

    @SerializedName("shop_url")
    public String shopWindowUrl;

    @SerializedName("store_detail_url")
    public String storeDetailUrl;

    @SerializedName("top_search_info")
    public ECTopSearchInfo topSearchInfo;

    public final StoreCartEntryConfig getCartEntryConfig() {
        return this.cartEntryConfig;
    }

    public final String getCustomServiceEntry() {
        return this.customServiceEntry;
    }

    public final ServiceEntryInfo getCustomServiceEntryInfo() {
        return this.customServiceEntryInfo;
    }

    public final boolean getDisplaySearch() {
        return this.displaySearch;
    }

    public final boolean getDisplayShopWindowEntry() {
        return this.displayShopWindowEntry;
    }

    public final Boolean getHideLiveInfo() {
        return this.hideLiveInfo;
    }

    public final boolean getHideStoreDetailEntry() {
        return this.hideStoreDetailEntry;
    }

    public final MoreEntryInfo getMoreEntryInfo() {
        return this.moreEntryInfo;
    }

    public final String getOrderUrl() {
        return this.orderUrl;
    }

    public final Integer getProductCount() {
        return this.productCount;
    }

    public final String getRedirectSchema() {
        return this.redirectSchema;
    }

    public final String getRedpacketEntrance() {
        return this.redpacketEntrance;
    }

    public final String getSearchHint() {
        return this.searchHint;
    }

    public final Integer getShopWindowProductCount() {
        return this.shopWindowProductCount;
    }

    public final String getShopWindowUrl() {
        return this.shopWindowUrl;
    }

    public final String getStoreDetailUrl() {
        return this.storeDetailUrl;
    }

    public final ECTopSearchInfo getTopSearchInfo() {
        return this.topSearchInfo;
    }

    public final void setCartEntryConfig(StoreCartEntryConfig storeCartEntryConfig) {
        this.cartEntryConfig = storeCartEntryConfig;
    }

    public final void setCustomServiceEntry(String str) {
        this.customServiceEntry = str;
    }

    public final void setCustomServiceEntryInfo(ServiceEntryInfo serviceEntryInfo) {
        this.customServiceEntryInfo = serviceEntryInfo;
    }

    public final void setDisplaySearch(boolean z) {
        this.displaySearch = z;
    }

    public final void setDisplayShopWindowEntry(boolean z) {
        this.displayShopWindowEntry = z;
    }

    public final void setHideLiveInfo(Boolean bool) {
        this.hideLiveInfo = bool;
    }

    public final void setHideStoreDetailEntry(boolean z) {
        this.hideStoreDetailEntry = z;
    }

    public final void setMoreEntryInfo(MoreEntryInfo moreEntryInfo) {
        this.moreEntryInfo = moreEntryInfo;
    }

    public final void setOrderUrl(String str) {
        this.orderUrl = str;
    }

    public final void setProductCount(Integer num) {
        this.productCount = num;
    }

    public final void setRedirectSchema(String str) {
        this.redirectSchema = str;
    }

    public final void setRedpacketEntrance(String str) {
        this.redpacketEntrance = str;
    }

    public final void setSearchHint(String str) {
        this.searchHint = str;
    }

    public final void setShopWindowProductCount(Integer num) {
        this.shopWindowProductCount = num;
    }

    public final void setShopWindowUrl(String str) {
        this.shopWindowUrl = str;
    }

    public final void setStoreDetailUrl(String str) {
        this.storeDetailUrl = str;
    }

    public final void setTopSearchInfo(ECTopSearchInfo eCTopSearchInfo) {
        this.topSearchInfo = eCTopSearchInfo;
    }
}
