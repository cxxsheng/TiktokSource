package com.bytedance.android.shopping.anchorv3.repository.dto;

import X.C340490DGi;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PageStyle implements Serializable {
    public static final C340490DGi Companion = new Object() { // from class: X.0DGi
    };

    @SerializedName("author_commission_switch")
    public Integer authorCommissionSwitch;

    @SerializedName("bg_high_light")
    public Integer bgHighLight;

    @SerializedName("card_shadow")
    public Integer cardShadow;

    @SerializedName("comment_style")
    public Integer commentStyle;

    @SerializedName("feed_desc")
    public String feedDesc;

    @SerializedName("feed_no_product_desc")
    public String feedNoProductDesc;

    @SerializedName("feed_show_all_desc")
    public String feedShowAllDesc;

    @SerializedName("header_cart_display")
    public Integer headerCartDisplay;

    @SerializedName("header_coupon_display")
    public Integer headerCouponDisplay;

    @SerializedName("header_coupon_half_screen_schema")
    public String headerCouponHalfScreenSchema;

    @SerializedName("header_coupon_schema")
    public String headerCouponSchema;

    @SerializedName("header_mall_display")
    public Integer headerMallDisplay;

    @SerializedName("header_search_display")
    public Integer headerSearchDisplay;

    @SerializedName("same_product_style")
    public Integer sameProductStyle;

    @SerializedName("same_product_switch")
    public Integer sameProductSwitch;

    @SerializedName("search_pdt_style")
    public int searchPdtStyle;

    @SerializedName("search_pdt_switch")
    public int searchPdtSwitch;

    @SerializedName("search_resource_style")
    public int searchResourceStyle;

    @SerializedName("show_count")
    public Integer showCount;

    @SerializedName("slide_style")
    public Integer slideStyle;

    @SerializedName("search_card_freq")
    public int searchCardFreq = -1;

    @SerializedName("window_entry_priority")
    public int windowEntryPriority = -1;

    public final Integer getAuthorCommissionSwitch() {
        return this.authorCommissionSwitch;
    }

    public final Integer getBgHighLight() {
        return this.bgHighLight;
    }

    public final Integer getCardShadow() {
        return this.cardShadow;
    }

    public final Integer getCommentStyle() {
        return this.commentStyle;
    }

    public final String getFeedDesc() {
        return this.feedDesc;
    }

    public final String getFeedNoProductDesc() {
        return this.feedNoProductDesc;
    }

    public final String getFeedShowAllDesc() {
        return this.feedShowAllDesc;
    }

    public final Integer getHeaderCartDisplay() {
        return this.headerCartDisplay;
    }

    public final Integer getHeaderCouponDisplay() {
        return this.headerCouponDisplay;
    }

    public final String getHeaderCouponHalfScreenSchema() {
        return this.headerCouponHalfScreenSchema;
    }

    public final String getHeaderCouponSchema() {
        return this.headerCouponSchema;
    }

    public final Integer getHeaderMallDisplay() {
        return this.headerMallDisplay;
    }

    public final Integer getHeaderSearchDisplay() {
        return this.headerSearchDisplay;
    }

    public final Integer getSameProductStyle() {
        return this.sameProductStyle;
    }

    public final Integer getSameProductSwitch() {
        return this.sameProductSwitch;
    }

    public final int getSearchCardFreq() {
        return this.searchCardFreq;
    }

    public final int getSearchPdtStyle() {
        return this.searchPdtStyle;
    }

    public final int getSearchPdtSwitch() {
        return this.searchPdtSwitch;
    }

    public final int getSearchResourceStyle() {
        return this.searchResourceStyle;
    }

    public final Integer getShowCount() {
        return this.showCount;
    }

    public final Integer getSlideStyle() {
        return this.slideStyle;
    }

    public final int getWindowEntryPriority() {
        return this.windowEntryPriority;
    }

    public final boolean isGuessULikeShowSearchPdt() {
        if (this.searchPdtSwitch > 0) {
            return true;
        }
        return false;
    }

    public final boolean searchCardWithPicture() {
        if (this.searchResourceStyle == 1) {
            return true;
        }
        return false;
    }

    public final boolean searchCardWithHashTag() {
        if (this.searchResourceStyle == 2) {
            return true;
        }
        return false;
    }

    public final void setAuthorCommissionSwitch(Integer num) {
        this.authorCommissionSwitch = num;
    }

    public final void setBgHighLight(Integer num) {
        this.bgHighLight = num;
    }

    public final void setCardShadow(Integer num) {
        this.cardShadow = num;
    }

    public final void setCommentStyle(Integer num) {
        this.commentStyle = num;
    }

    public final void setFeedDesc(String str) {
        this.feedDesc = str;
    }

    public final void setFeedNoProductDesc(String str) {
        this.feedNoProductDesc = str;
    }

    public final void setFeedShowAllDesc(String str) {
        this.feedShowAllDesc = str;
    }

    public final void setHeaderCartDisplay(Integer num) {
        this.headerCartDisplay = num;
    }

    public final void setHeaderCouponDisplay(Integer num) {
        this.headerCouponDisplay = num;
    }

    public final void setHeaderCouponHalfScreenSchema(String str) {
        this.headerCouponHalfScreenSchema = str;
    }

    public final void setHeaderCouponSchema(String str) {
        this.headerCouponSchema = str;
    }

    public final void setHeaderMallDisplay(Integer num) {
        this.headerMallDisplay = num;
    }

    public final void setHeaderSearchDisplay(Integer num) {
        this.headerSearchDisplay = num;
    }

    public final void setSameProductStyle(Integer num) {
        this.sameProductStyle = num;
    }

    public final void setSameProductSwitch(Integer num) {
        this.sameProductSwitch = num;
    }

    public final void setSearchCardFreq(int i) {
        this.searchCardFreq = i;
    }

    public final void setSearchPdtStyle(int i) {
        this.searchPdtStyle = i;
    }

    public final void setSearchPdtSwitch(int i) {
        this.searchPdtSwitch = i;
    }

    public final void setSearchResourceStyle(int i) {
        this.searchResourceStyle = i;
    }

    public final void setShowCount(Integer num) {
        this.showCount = num;
    }

    public final void setSlideStyle(Integer num) {
        this.slideStyle = num;
    }

    public final void setWindowEntryPriority(int i) {
        this.windowEntryPriority = i;
    }
}
