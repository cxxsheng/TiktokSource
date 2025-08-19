package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ShowPopViewParams {

    @SerializedName("anchor_view_name")
    public final String anchorViewName;

    @SerializedName("bubble_type")
    public final Integer bubbleType;

    @SerializedName("card_type")
    public final Integer cardType;

    @SerializedName("origin_info")
    public final JsonObject originInfo;

    @SerializedName("pop_props")
    public final JsonObject popProps;

    @SerializedName("show_name")
    public final String showName;

    public final ShowPopViewParams copy(Integer num, String str, String str2, Integer num2, JsonObject jsonObject, JsonObject jsonObject2) {
        return new ShowPopViewParams(num, str, str2, num2, jsonObject, jsonObject2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowPopViewParams)) {
            return false;
        }
        ShowPopViewParams showPopViewParams = (ShowPopViewParams) obj;
        return Intrinsics.areEqual(this.cardType, showPopViewParams.cardType) && Intrinsics.areEqual(this.showName, showPopViewParams.showName) && Intrinsics.areEqual(this.anchorViewName, showPopViewParams.anchorViewName) && Intrinsics.areEqual(this.bubbleType, showPopViewParams.bubbleType) && Intrinsics.areEqual(this.originInfo, showPopViewParams.originInfo) && Intrinsics.areEqual(this.popProps, showPopViewParams.popProps);
    }

    public int hashCode() {
        Integer num = this.cardType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.showName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.anchorViewName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.bubbleType;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        JsonObject jsonObject = this.originInfo;
        int iHashCode5 = (iHashCode4 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        JsonObject jsonObject2 = this.popProps;
        return iHashCode5 + (jsonObject2 != null ? jsonObject2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowPopViewParams(cardType=");
        sb.append(this.cardType);
        sb.append(", showName=");
        sb.append(this.showName);
        sb.append(", anchorViewName=");
        sb.append(this.anchorViewName);
        sb.append(", bubbleType=");
        sb.append(this.bubbleType);
        sb.append(", originInfo=");
        sb.append(this.originInfo);
        sb.append(", popProps=");
        sb.append(this.popProps);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAnchorViewName() {
        return this.anchorViewName;
    }

    public final Integer getBubbleType() {
        return this.bubbleType;
    }

    public final Integer getCardType() {
        return this.cardType;
    }

    public final JsonObject getOriginInfo() {
        return this.originInfo;
    }

    public final JsonObject getPopProps() {
        return this.popProps;
    }

    public final String getShowName() {
        return this.showName;
    }

    public ShowPopViewParams() {
        this(null, null, null, null, null, null);
    }

    public ShowPopViewParams(Integer num, String str, String str2, Integer num2, JsonObject jsonObject, JsonObject jsonObject2) {
        this.cardType = num;
        this.showName = str;
        this.anchorViewName = str2;
        this.bubbleType = num2;
        this.originInfo = jsonObject;
        this.popProps = jsonObject2;
    }
}
