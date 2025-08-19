package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public final class ShopInfo implements Serializable {

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("enter_shop_icon_color")
    public ColorConfig enterShopIconColor;

    @SerializedName("enter_shop_left_icon")
    public PicConfig enterShopLeftIcon;

    @SerializedName("enter_shop_lowest_price")
    public String enterShopLowestPrice;

    @SerializedName("enter_shop_text")
    public String enterShopText;

    @SerializedName("enter_shop_text_color")
    public ColorConfig enterShopTextColor;

    @SerializedName("extra_info_map")
    public Map<String, ? extends Object> extraInfoMap;

    @SerializedName("jump_type")
    public int jumpType;

    @SerializedName("schema")
    public String schema;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("shop_logo")
    public UrlModel shopLogo;

    @SerializedName("shop_name")
    public String shopName;

    @SerializedName("shop_name_background_color")
    public String shopNameBackgroundColor;

    @SerializedName("shop_name_color")
    public String shopNameColor;

    @SerializedName("store_id")
    public String storeId;

    @SerializedName("tag")
    public String tag;

    @SerializedName("ui_style")
    public Integer uiStyle = 0;

    @SerializedName("is_bg_hidden")
    public Boolean isBgHidden = Boolean.FALSE;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final ColorConfig getEnterShopIconColor() {
        return this.enterShopIconColor;
    }

    public final PicConfig getEnterShopLeftIcon() {
        return this.enterShopLeftIcon;
    }

    public final String getEnterShopLowestPrice() {
        return this.enterShopLowestPrice;
    }

    public final String getEnterShopText() {
        return this.enterShopText;
    }

    public final ColorConfig getEnterShopTextColor() {
        return this.enterShopTextColor;
    }

    public final Map<String, Object> getExtraInfoMap() {
        return this.extraInfoMap;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final UrlModel getShopLogo() {
        return this.shopLogo;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final String getShopNameBackgroundColor() {
        return this.shopNameBackgroundColor;
    }

    public final String getShopNameColor() {
        return this.shopNameColor;
    }

    public final String getStoreId() {
        return this.storeId;
    }

    public final String getTag() {
        return this.tag;
    }

    public final Integer getUiStyle() {
        return this.uiStyle;
    }

    public final Boolean isBgHidden() {
        return this.isBgHidden;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setBgHidden(Boolean bool) {
        this.isBgHidden = bool;
    }

    public final void setEnterShopIconColor(ColorConfig colorConfig) {
        this.enterShopIconColor = colorConfig;
    }

    public final void setEnterShopLeftIcon(PicConfig picConfig) {
        this.enterShopLeftIcon = picConfig;
    }

    public final void setEnterShopLowestPrice(String str) {
        this.enterShopLowestPrice = str;
    }

    public final void setEnterShopText(String str) {
        this.enterShopText = str;
    }

    public final void setEnterShopTextColor(ColorConfig colorConfig) {
        this.enterShopTextColor = colorConfig;
    }

    public final void setExtraInfoMap(Map<String, ? extends Object> map) {
        this.extraInfoMap = map;
    }

    public final void setJumpType(int i) {
        this.jumpType = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShopLogo(UrlModel urlModel) {
        this.shopLogo = urlModel;
    }

    public final void setShopName(String str) {
        this.shopName = str;
    }

    public final void setShopNameBackgroundColor(String str) {
        this.shopNameBackgroundColor = str;
    }

    public final void setShopNameColor(String str) {
        this.shopNameColor = str;
    }

    public final void setStoreId(String str) {
        this.storeId = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setUiStyle(Integer num) {
        this.uiStyle = num;
    }
}
