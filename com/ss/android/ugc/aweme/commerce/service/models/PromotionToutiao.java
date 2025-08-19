package com.ss.android.ugc.aweme.commerce.service.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class PromotionToutiao implements Serializable {

    @SerializedName("appointment")
    public PromotionAppointment appointment;

    @SerializedName("button")
    public CommerceToutiaoButton button;

    @SerializedName("cart_url")
    public String cartUrl;

    @SerializedName("coupon_rule")
    public List<String> couponRule;

    @SerializedName("delivery_delay_text")
    public String deliveryDelayText;

    @SerializedName("im_url")
    public String imUrl;

    @SerializedName("order_tma_url")
    public String orderTmaUrl;

    @SerializedName("order_url")
    public String orderUrl;

    @SerializedName("origin_id")
    public String originId;

    @SerializedName("origin_type")
    public String originType;

    @SerializedName("pre_sale")
    public PromotionPreSale preSale;

    @SerializedName("full_reduction")
    public TouTiaoFullReductionInfo reductionInfo;

    @SerializedName("sec_kill_info")
    public SeckillInfo secKillInfo;

    @SerializedName("shop_name")
    public String shopName;

    @SerializedName("sku")
    public String skuJsonString;

    @SerializedName("title_prefix")
    public String titlePrefix;

    @SerializedName("virtual_promotion")
    public VirtualPromotionBean virtualPromotion;

    @SerializedName("need_check")
    public Boolean needCheck = Boolean.TRUE;

    @SerializedName("already_buy")
    public Boolean alreadyBuy = Boolean.FALSE;

    public final Boolean getAlreadyBuy() {
        return this.alreadyBuy;
    }

    public final PromotionAppointment getAppointment() {
        return this.appointment;
    }

    public final CommerceToutiaoButton getButton() {
        return this.button;
    }

    public final String getCartUrl() {
        return this.cartUrl;
    }

    public final List<String> getCouponRule() {
        return this.couponRule;
    }

    public final String getDeliveryDelayText() {
        return this.deliveryDelayText;
    }

    public final String getImUrl() {
        return this.imUrl;
    }

    public final Boolean getNeedCheck() {
        return this.needCheck;
    }

    public final String getOrderTmaUrl() {
        return this.orderTmaUrl;
    }

    public final String getOrderUrl() {
        return this.orderUrl;
    }

    public final String getOriginId() {
        return this.originId;
    }

    public final String getOriginType() {
        return this.originType;
    }

    public final PromotionPreSale getPreSale() {
        return this.preSale;
    }

    public final TouTiaoFullReductionInfo getReductionInfo() {
        return this.reductionInfo;
    }

    public final SeckillInfo getSecKillInfo() {
        return this.secKillInfo;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final String getSkuJsonString() {
        return this.skuJsonString;
    }

    public final String getTitlePrefix() {
        return this.titlePrefix;
    }

    public final VirtualPromotionBean getVirtualPromotion() {
        return this.virtualPromotion;
    }

    public final void setAlreadyBuy(Boolean bool) {
        this.alreadyBuy = bool;
    }

    public final void setAppointment(PromotionAppointment promotionAppointment) {
        this.appointment = promotionAppointment;
    }

    public final void setButton(CommerceToutiaoButton commerceToutiaoButton) {
        this.button = commerceToutiaoButton;
    }

    public final void setCartUrl(String str) {
        this.cartUrl = str;
    }

    public final void setCouponRule(List<String> list) {
        this.couponRule = list;
    }

    public final void setDeliveryDelayText(String str) {
        this.deliveryDelayText = str;
    }

    public final void setImUrl(String str) {
        this.imUrl = str;
    }

    public final void setNeedCheck(Boolean bool) {
        this.needCheck = bool;
    }

    public final void setOrderTmaUrl(String str) {
        this.orderTmaUrl = str;
    }

    public final void setOrderUrl(String str) {
        this.orderUrl = str;
    }

    public final void setOriginId(String str) {
        this.originId = str;
    }

    public final void setOriginType(String str) {
        this.originType = str;
    }

    public final void setPreSale(PromotionPreSale promotionPreSale) {
        this.preSale = promotionPreSale;
    }

    public final void setReductionInfo(TouTiaoFullReductionInfo touTiaoFullReductionInfo) {
        this.reductionInfo = touTiaoFullReductionInfo;
    }

    public final void setSecKillInfo(SeckillInfo seckillInfo) {
        this.secKillInfo = seckillInfo;
    }

    public final void setShopName(String str) {
        this.shopName = str;
    }

    public final void setSkuJsonString(String str) {
        this.skuJsonString = str;
    }

    public final void setTitlePrefix(String str) {
        this.titlePrefix = str;
    }

    public final void setVirtualPromotion(VirtualPromotionBean virtualPromotionBean) {
        this.virtualPromotion = virtualPromotionBean;
    }
}
