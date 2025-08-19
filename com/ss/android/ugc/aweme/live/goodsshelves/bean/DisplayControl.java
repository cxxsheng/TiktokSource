package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class DisplayControl implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("button_jump_url_type")
    public final Integer buttonJumpType;

    @SerializedName("button_jump_url")
    public final String buttonJumpUrl;

    @SerializedName("buy_button_text")
    public final String buyButtonText;

    @SerializedName("click_buy_tips")
    public final String clickBuyTips;

    @SerializedName("pay_price")
    public final String finalPrice;

    @SerializedName("is_button_grayed")
    public final Integer isButtonGrayed;

    @SerializedName("is_coupon_product")
    public final Integer isCouponProduct;

    @SerializedName("is_support_buy")
    public final Boolean isSupportBuy;

    @SerializedName("mantle_text")
    public final String mantleText;

    @SerializedName("pre_price_text")
    public final String prefixPrice;

    public static final class Companion {
    }

    public final DisplayControl copy(String str, Integer num, Boolean bool, String str2, String str3, String str4, String str5, String str6, Integer num2, Integer num3) {
        return new DisplayControl(str, num, bool, str2, str3, str4, str5, str6, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayControl)) {
            return false;
        }
        DisplayControl displayControl = (DisplayControl) obj;
        return Intrinsics.areEqual(this.buyButtonText, displayControl.buyButtonText) && Intrinsics.areEqual(this.isCouponProduct, displayControl.isCouponProduct) && Intrinsics.areEqual(this.isSupportBuy, displayControl.isSupportBuy) && Intrinsics.areEqual(this.clickBuyTips, displayControl.clickBuyTips) && Intrinsics.areEqual(this.prefixPrice, displayControl.prefixPrice) && Intrinsics.areEqual(this.finalPrice, displayControl.finalPrice) && Intrinsics.areEqual(this.mantleText, displayControl.mantleText) && Intrinsics.areEqual(this.buttonJumpUrl, displayControl.buttonJumpUrl) && Intrinsics.areEqual(this.buttonJumpType, displayControl.buttonJumpType) && Intrinsics.areEqual(this.isButtonGrayed, displayControl.isButtonGrayed);
    }

    public int hashCode() {
        String str = this.buyButtonText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.isCouponProduct;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isSupportBuy;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.clickBuyTips;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.prefixPrice;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.finalPrice;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mantleText;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.buttonJumpUrl;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.buttonJumpType;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.isButtonGrayed;
        return iHashCode9 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisplayControl(buyButtonText=");
        sb.append(this.buyButtonText);
        sb.append(", isCouponProduct=");
        sb.append(this.isCouponProduct);
        sb.append(", isSupportBuy=");
        sb.append(this.isSupportBuy);
        sb.append(", clickBuyTips=");
        sb.append(this.clickBuyTips);
        sb.append(", prefixPrice=");
        sb.append(this.prefixPrice);
        sb.append(", finalPrice=");
        sb.append(this.finalPrice);
        sb.append(", mantleText=");
        sb.append(this.mantleText);
        sb.append(", buttonJumpUrl=");
        sb.append(this.buttonJumpUrl);
        sb.append(", buttonJumpType=");
        sb.append(this.buttonJumpType);
        sb.append(", isButtonGrayed=");
        sb.append(this.isButtonGrayed);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getButtonJumpType() {
        return this.buttonJumpType;
    }

    public final String getButtonJumpUrl() {
        return this.buttonJumpUrl;
    }

    public final String getBuyButtonText() {
        return this.buyButtonText;
    }

    public final String getClickBuyTips() {
        return this.clickBuyTips;
    }

    public final String getFinalPrice() {
        return this.finalPrice;
    }

    public final String getMantleText() {
        return this.mantleText;
    }

    public final String getPrefixPrice() {
        return this.prefixPrice;
    }

    public final Integer isButtonGrayed() {
        return this.isButtonGrayed;
    }

    public final Integer isCouponProduct() {
        return this.isCouponProduct;
    }

    public final Boolean isSupportBuy() {
        return this.isSupportBuy;
    }

    public DisplayControl() {
        this("去抢购", 0, Boolean.TRUE, "", "", "", "", "", 1, 0);
    }

    public DisplayControl(String str, Integer num, Boolean bool, String str2, String str3, String str4, String str5, String str6, Integer num2, Integer num3) {
        this.buyButtonText = str;
        this.isCouponProduct = num;
        this.isSupportBuy = bool;
        this.clickBuyTips = str2;
        this.prefixPrice = str3;
        this.finalPrice = str4;
        this.mantleText = str5;
        this.buttonJumpUrl = str6;
        this.buttonJumpType = num2;
        this.isButtonGrayed = num3;
    }
}
