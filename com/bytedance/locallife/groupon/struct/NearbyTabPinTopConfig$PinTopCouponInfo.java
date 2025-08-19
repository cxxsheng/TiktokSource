package com.bytedance.locallife.groupon.struct;

import com.bytedance.locallife.dito.common.data.UrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyTabPinTopConfig$PinTopCouponInfo {

    @SerializedName("action_text")
    public final String actionText;
    public String actionType;

    @SerializedName("close_action_text")
    public final String closeActionText;

    @SerializedName("coupon_info")
    public final NearbyTabPinTopConfig$CouponInfo couponInfo;

    @SerializedName("highlight_text")
    public final String highLightText;

    @SerializedName("component_id")
    public final String id;

    @SerializedName("image_url")
    public final UrlModel imageUrl;

    @SerializedName("pintop_text")
    public final String pinTopText;

    @SerializedName("show_time")
    public final Integer showTime;
    public TopGuideType type;

    public final NearbyTabPinTopConfig$PinTopCouponInfo copy(UrlModel urlModel, String str, String str2, NearbyTabPinTopConfig$CouponInfo nearbyTabPinTopConfig$CouponInfo, String str3, Integer num, String str4, String str5) {
        return new NearbyTabPinTopConfig$PinTopCouponInfo(urlModel, str, str2, nearbyTabPinTopConfig$CouponInfo, str3, num, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyTabPinTopConfig$PinTopCouponInfo)) {
            return false;
        }
        NearbyTabPinTopConfig$PinTopCouponInfo nearbyTabPinTopConfig$PinTopCouponInfo = (NearbyTabPinTopConfig$PinTopCouponInfo) obj;
        return Intrinsics.areEqual(this.imageUrl, nearbyTabPinTopConfig$PinTopCouponInfo.imageUrl) && Intrinsics.areEqual(this.pinTopText, nearbyTabPinTopConfig$PinTopCouponInfo.pinTopText) && Intrinsics.areEqual(this.highLightText, nearbyTabPinTopConfig$PinTopCouponInfo.highLightText) && Intrinsics.areEqual(this.couponInfo, nearbyTabPinTopConfig$PinTopCouponInfo.couponInfo) && Intrinsics.areEqual(this.actionText, nearbyTabPinTopConfig$PinTopCouponInfo.actionText) && Intrinsics.areEqual(this.showTime, nearbyTabPinTopConfig$PinTopCouponInfo.showTime) && Intrinsics.areEqual(this.id, nearbyTabPinTopConfig$PinTopCouponInfo.id) && Intrinsics.areEqual(this.closeActionText, nearbyTabPinTopConfig$PinTopCouponInfo.closeActionText);
    }

    public int getPriority() {
        return 5;
    }

    public String getScene() {
        return "pintop_dialog";
    }

    public int hashCode() {
        UrlModel urlModel = this.imageUrl;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.pinTopText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.highLightText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        NearbyTabPinTopConfig$CouponInfo nearbyTabPinTopConfig$CouponInfo = this.couponInfo;
        int iHashCode4 = (iHashCode3 + (nearbyTabPinTopConfig$CouponInfo == null ? 0 : nearbyTabPinTopConfig$CouponInfo.hashCode())) * 31;
        String str3 = this.actionText;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.showTime;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.id;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.closeActionText;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinTopCouponInfo(imageUrl=");
        sb.append(this.imageUrl);
        sb.append(", pinTopText=");
        sb.append(this.pinTopText);
        sb.append(", highLightText=");
        sb.append(this.highLightText);
        sb.append(", couponInfo=");
        sb.append(this.couponInfo);
        sb.append(", actionText=");
        sb.append(this.actionText);
        sb.append(", showTime=");
        sb.append(this.showTime);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", closeActionText=");
        sb.append(this.closeActionText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActionText() {
        return this.actionText;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getCloseActionText() {
        return this.closeActionText;
    }

    public final NearbyTabPinTopConfig$CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public TopGuideType getGuideType() {
        return this.type;
    }

    public final String getHighLightText() {
        return this.highLightText;
    }

    public final String getId() {
        return this.id;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final String getPinTopText() {
        return this.pinTopText;
    }

    public final Integer getShowTime() {
        return this.showTime;
    }

    public final TopGuideType getType() {
        return this.type;
    }

    public String getComponentId() {
        String str = this.id;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getText() {
        String str = this.pinTopText;
        if (str == null) {
            return "";
        }
        return str;
    }

    public NearbyTabPinTopConfig$PinTopCouponInfo() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setActionType(String str) {
        this.actionType = str;
    }

    public final void setType(TopGuideType topGuideType) {
        this.type = topGuideType;
    }

    public NearbyTabPinTopConfig$PinTopCouponInfo(UrlModel urlModel, String str, String str2, NearbyTabPinTopConfig$CouponInfo nearbyTabPinTopConfig$CouponInfo, String str3, Integer num, String str4, String str5) {
        this.imageUrl = urlModel;
        this.pinTopText = str;
        this.highLightText = str2;
        this.couponInfo = nearbyTabPinTopConfig$CouponInfo;
        this.actionText = str3;
        this.showTime = num;
        this.id = str4;
        this.closeActionText = str5;
    }
}
