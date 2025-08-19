package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchClickLinkConfig;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImage;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FloatingBgColor;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class BusinessExtra implements Serializable {

    @SerializedName("ecom_same_cnt")
    public int ecomSameCnt;

    @SerializedName("ecom_same_cnt_text")
    public String ecomSameCntText;

    @SerializedName("feedback_config")
    public SearchClickLinkConfig feedbackConfig;

    @SerializedName("floating_bg_color")
    public FloatingBgColor floatingBgColor;

    @SerializedName("format")
    public String format;

    @SerializedName("full_screen_bg_image")
    public BackgroundImage fullScreenBgImage;

    @SerializedName("no_result_config")
    public SearchClickLinkConfig noResultConfig;

    @SerializedName("search_schema")
    public String searchSchema;

    @SerializedName("shopping_cart")
    public ShoppingCart shoppingCart;

    @SerializedName("result_from")
    public Integer resultFrom = 0;

    @SerializedName("query_correct_type")
    public int queryCorrectType = 1;

    @SerializedName("shown_count")
    public Integer shownCount = 0;

    public final int getEcomSameCnt() {
        return this.ecomSameCnt;
    }

    public final String getEcomSameCntText() {
        return this.ecomSameCntText;
    }

    public final SearchClickLinkConfig getFeedbackConfig() {
        return this.feedbackConfig;
    }

    public final FloatingBgColor getFloatingBgColor() {
        return this.floatingBgColor;
    }

    public final String getFormat() {
        return this.format;
    }

    public final BackgroundImage getFullScreenBgImage() {
        return this.fullScreenBgImage;
    }

    public final SearchClickLinkConfig getNoResultConfig() {
        return this.noResultConfig;
    }

    public final int getQueryCorrectType() {
        return this.queryCorrectType;
    }

    public final Integer getResultFrom() {
        return this.resultFrom;
    }

    public final String getSearchSchema() {
        return this.searchSchema;
    }

    public final ShoppingCart getShoppingCart() {
        return this.shoppingCart;
    }

    public final Integer getShownCount() {
        return this.shownCount;
    }

    public final void setEcomSameCnt(int i) {
        this.ecomSameCnt = i;
    }

    public final void setEcomSameCntText(String str) {
        this.ecomSameCntText = str;
    }

    public final void setFeedbackConfig(SearchClickLinkConfig searchClickLinkConfig) {
        this.feedbackConfig = searchClickLinkConfig;
    }

    public final void setFloatingBgColor(FloatingBgColor floatingBgColor) {
        this.floatingBgColor = floatingBgColor;
    }

    public final void setFormat(String str) {
        this.format = str;
    }

    public final void setFullScreenBgImage(BackgroundImage backgroundImage) {
        this.fullScreenBgImage = backgroundImage;
    }

    public final void setNoResultConfig(SearchClickLinkConfig searchClickLinkConfig) {
        this.noResultConfig = searchClickLinkConfig;
    }

    public final void setQueryCorrectType(int i) {
        this.queryCorrectType = i;
    }

    public final void setResultFrom(Integer num) {
        this.resultFrom = num;
    }

    public final void setSearchSchema(String str) {
        this.searchSchema = str;
    }

    public final void setShoppingCart(ShoppingCart shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public final void setShownCount(Integer num) {
        this.shownCount = num;
    }
}
