package com.bytedance.android.shopping.threed.repository.dto;

import com.bytedance.android.ec.model.ButtonTime;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.ButtonTipsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLink;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyButtonComponent extends CommerceBaseResponse {

    @SerializedName("already_buy")
    public final Boolean alreadyBuy;

    @SerializedName("apply_coupon")
    public final Integer applyCoupon;

    @SerializedName("apply_coupon_price")
    public final Long applyCouponPrice;

    @SerializedName("button_time")
    public final ButtonTime buttonTime;

    @SerializedName("button_tips")
    public final ButtonTipsStruct buttonTips;

    @SerializedName("button_type")
    public final Integer buttonType;

    @SerializedName("price")
    public final Long discountPrice;

    @SerializedName("gray_button")
    public final Boolean grayButton;

    @SerializedName("links")
    public final PromotionProductLink links;

    @SerializedName("need_check_sku")
    public final Boolean needCheckSku;

    @SerializedName("order_status")
    public final Integer orderStatus;

    @SerializedName("pay_type")
    public final Integer payType;

    @SerializedName("sub_text")
    public final String subText;

    @SerializedName("text")
    public final String text;

    @SerializedName("tips")
    public final String tips;

    @SerializedName("word_color")
    public final String wordColor;

    public final BuyButtonComponent copy(PromotionProductLink promotionProductLink, String str, String str2, Integer num, Integer num2, Long l, Boolean bool, Boolean bool2, Integer num3, ButtonTipsStruct buttonTipsStruct, String str3, Boolean bool3, ButtonTime buttonTime, Integer num4, String str4, Long l2) {
        return new BuyButtonComponent(promotionProductLink, str, str2, num, num2, l, bool, bool2, num3, buttonTipsStruct, str3, bool3, buttonTime, num4, str4, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BuyButtonComponent)) {
            return false;
        }
        BuyButtonComponent buyButtonComponent = (BuyButtonComponent) obj;
        return Intrinsics.areEqual(this.links, buyButtonComponent.links) && Intrinsics.areEqual(this.text, buyButtonComponent.text) && Intrinsics.areEqual(this.subText, buyButtonComponent.subText) && Intrinsics.areEqual(this.orderStatus, buyButtonComponent.orderStatus) && Intrinsics.areEqual(this.applyCoupon, buyButtonComponent.applyCoupon) && Intrinsics.areEqual(this.applyCouponPrice, buyButtonComponent.applyCouponPrice) && Intrinsics.areEqual(this.alreadyBuy, buyButtonComponent.alreadyBuy) && Intrinsics.areEqual(this.needCheckSku, buyButtonComponent.needCheckSku) && Intrinsics.areEqual(this.payType, buyButtonComponent.payType) && Intrinsics.areEqual(this.buttonTips, buyButtonComponent.buttonTips) && Intrinsics.areEqual(this.wordColor, buyButtonComponent.wordColor) && Intrinsics.areEqual(this.grayButton, buyButtonComponent.grayButton) && Intrinsics.areEqual(this.buttonTime, buyButtonComponent.buttonTime) && Intrinsics.areEqual(this.buttonType, buyButtonComponent.buttonType) && Intrinsics.areEqual(this.tips, buyButtonComponent.tips) && Intrinsics.areEqual(this.discountPrice, buyButtonComponent.discountPrice);
    }

    public int hashCode() {
        PromotionProductLink promotionProductLink = this.links;
        int iHashCode = (promotionProductLink == null ? 0 : promotionProductLink.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.orderStatus;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.applyCoupon;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.applyCouponPrice;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.alreadyBuy;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.needCheckSku;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num3 = this.payType;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        ButtonTipsStruct buttonTipsStruct = this.buttonTips;
        int iHashCode10 = (iHashCode9 + (buttonTipsStruct == null ? 0 : buttonTipsStruct.hashCode())) * 31;
        String str3 = this.wordColor;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool3 = this.grayButton;
        int iHashCode12 = (iHashCode11 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        ButtonTime buttonTime = this.buttonTime;
        int iHashCode13 = (iHashCode12 + (buttonTime == null ? 0 : buttonTime.hashCode())) * 31;
        Integer num4 = this.buttonType;
        int iHashCode14 = (iHashCode13 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.tips;
        int iHashCode15 = (iHashCode14 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l2 = this.discountPrice;
        return iHashCode15 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "BuyButtonComponent(links=" + this.links + ", text=" + this.text + ", subText=" + this.subText + ", orderStatus=" + this.orderStatus + ", applyCoupon=" + this.applyCoupon + ", applyCouponPrice=" + this.applyCouponPrice + ", alreadyBuy=" + this.alreadyBuy + ", needCheckSku=" + this.needCheckSku + ", payType=" + this.payType + ", buttonTips=" + this.buttonTips + ", wordColor=" + this.wordColor + ", grayButton=" + this.grayButton + ", buttonTime=" + this.buttonTime + ", buttonType=" + this.buttonType + ", tips=" + this.tips + ", discountPrice=" + this.discountPrice + ')';
    }

    public final Boolean getAlreadyBuy() {
        return this.alreadyBuy;
    }

    public final Integer getApplyCoupon() {
        return this.applyCoupon;
    }

    public final Long getApplyCouponPrice() {
        return this.applyCouponPrice;
    }

    public final ButtonTime getButtonTime() {
        return this.buttonTime;
    }

    public final ButtonTipsStruct getButtonTips() {
        return this.buttonTips;
    }

    public final Integer getButtonType() {
        return this.buttonType;
    }

    public final Long getDiscountPrice() {
        return this.discountPrice;
    }

    public final Boolean getGrayButton() {
        return this.grayButton;
    }

    public final PromotionProductLink getLinks() {
        return this.links;
    }

    public final Boolean getNeedCheckSku() {
        return this.needCheckSku;
    }

    public final Integer getOrderStatus() {
        return this.orderStatus;
    }

    public final Integer getPayType() {
        return this.payType;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTips() {
        return this.tips;
    }

    public final String getWordColor() {
        return this.wordColor;
    }

    public BuyButtonComponent() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public BuyButtonComponent(PromotionProductLink promotionProductLink, String str, String str2, Integer num, Integer num2, Long l, Boolean bool, Boolean bool2, Integer num3, ButtonTipsStruct buttonTipsStruct, String str3, Boolean bool3, ButtonTime buttonTime, Integer num4, String str4, Long l2) {
        this.links = promotionProductLink;
        this.text = str;
        this.subText = str2;
        this.orderStatus = num;
        this.applyCoupon = num2;
        this.applyCouponPrice = l;
        this.alreadyBuy = bool;
        this.needCheckSku = bool2;
        this.payType = num3;
        this.buttonTips = buttonTipsStruct;
        this.wordColor = str3;
        this.grayButton = bool3;
        this.buttonTime = buttonTime;
        this.buttonType = num4;
        this.tips = str4;
        this.discountPrice = l2;
    }
}
