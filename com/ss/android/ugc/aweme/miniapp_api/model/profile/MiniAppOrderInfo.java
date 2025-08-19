package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MiniAppOrderInfo {

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("app_name")
    public String appName;

    @SerializedName("button_msg")
    public String buttonMsg;

    @SerializedName("card_id")
    public String cardId;

    @SerializedName("card_type")
    public String cardType;

    @SerializedName("coupon_info")
    public String couponInfo;

    @SerializedName("current_price")
    public String currentPrice;

    @SerializedName("expire_time")
    public String expireTime;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("icon")
    public String icon;

    @SerializedName("image")
    public String image;

    @SerializedName("image_extra")
    public DistributeImageExtra imageExtra;

    @SerializedName("index")
    public String index;
    public boolean isAuto;
    public boolean isClicked;
    public boolean isShowed;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("main_title")
    public String mainTitle;

    @SerializedName("message_info")
    public SubscribeMsgStruct messageInfo;

    @SerializedName("order_status_tag")
    public String orderStatusTag;

    @SerializedName("original_price")
    public String originalPrice;

    @SerializedName("schema")
    public String schema;

    @SerializedName("status")
    public String status;

    @SerializedName("style")
    public int style;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName("tag")
    public String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public int type;

    @SerializedName("undertake")
    public Boolean undertake;

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getButtonMsg() {
        return this.buttonMsg;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getCouponInfo() {
        return this.couponInfo;
    }

    public final String getCurrentPrice() {
        return this.currentPrice;
    }

    public final String getExpireTime() {
        return this.expireTime;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getImage() {
        return this.image;
    }

    public final DistributeImageExtra getImageExtra() {
        return this.imageExtra;
    }

    public final String getIndex() {
        return this.index;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getMainTitle() {
        return this.mainTitle;
    }

    public final SubscribeMsgStruct getMessageInfo() {
        return this.messageInfo;
    }

    public final String getOrderStatusTag() {
        return this.orderStatusTag;
    }

    public final String getOriginalPrice() {
        return this.originalPrice;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getStatus() {
        return this.status;
    }

    public final int getStyle() {
        return this.style;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final Boolean getUndertake() {
        return this.undertake;
    }

    public final boolean isAuto() {
        return this.isAuto;
    }

    public final boolean isClicked() {
        return this.isClicked;
    }

    public final boolean isShowed() {
        return this.isShowed;
    }

    public MiniAppOrderInfo() {
        this.isAuto = true;
    }

    public final LandingPageMiniAppInfo parseToMiniAppInfo() {
        LandingPageMiniAppInfo landingPageMiniAppInfo = new LandingPageMiniAppInfo();
        landingPageMiniAppInfo.setAppId(this.appId);
        landingPageMiniAppInfo.setAppName(this.appName);
        landingPageMiniAppInfo.setIcon(this.icon);
        landingPageMiniAppInfo.setSchema(this.schema);
        landingPageMiniAppInfo.setType(this.type);
        landingPageMiniAppInfo.setIndex(this.index);
        return landingPageMiniAppInfo;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAuto(boolean z) {
        this.isAuto = z;
    }

    public final void setButtonMsg(String str) {
        this.buttonMsg = str;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setCardType(String str) {
        this.cardType = str;
    }

    public final void setClicked(boolean z) {
        this.isClicked = z;
    }

    public final void setCouponInfo(String str) {
        this.couponInfo = str;
    }

    public final void setCurrentPrice(String str) {
        this.currentPrice = str;
    }

    public final void setExpireTime(String str) {
        this.expireTime = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final void setImageExtra(DistributeImageExtra distributeImageExtra) {
        this.imageExtra = distributeImageExtra;
    }

    public final void setIndex(String str) {
        this.index = str;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setMainTitle(String str) {
        this.mainTitle = str;
    }

    public final void setMessageInfo(SubscribeMsgStruct subscribeMsgStruct) {
        this.messageInfo = subscribeMsgStruct;
    }

    public final void setOrderStatusTag(String str) {
        this.orderStatusTag = str;
    }

    public final void setOriginalPrice(String str) {
        this.originalPrice = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShowed(boolean z) {
        this.isShowed = z;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setStyle(int i) {
        this.style = i;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUndertake(Boolean bool) {
        this.undertake = bool;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniAppOrderInfo(MiniAppOrderInfo info) {
        this();
        Intrinsics.checkNotNullParameter(info, "info");
        this.appId = info.appId;
        this.appName = info.appName;
        this.icon = info.icon;
        this.type = info.type;
        this.schema = info.schema;
        this.tag = info.tag;
        this.image = info.image;
        this.buttonMsg = info.buttonMsg;
        this.index = info.index;
        this.orderStatusTag = info.orderStatusTag;
        this.logExtra = info.logExtra;
    }
}
