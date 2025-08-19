package com.bytedance.android.livesdk.livecommerce.skin.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLiveLayoutConfig implements Serializable {

    @SerializedName("bottom_margin")
    public final Integer bottomMargin;

    @SerializedName("bottom_padding")
    public final Integer bottomPadding;

    @SerializedName("height")
    public final Integer height;

    @SerializedName("left_margin")
    public final Integer leftMargin;

    @SerializedName("left_padding")
    public final Integer leftPadding;

    @SerializedName("right_margin")
    public final Integer rightMargin;

    @SerializedName("right_padding")
    public final Integer rightPadding;

    @SerializedName("top_margin")
    public final Integer topMargin;

    @SerializedName("top_padding")
    public final Integer topPadding;

    @SerializedName("width")
    public final Integer width;

    @SerializedName("width_self_adapt")
    public final Boolean widthSelfAdapt;

    public final ECLiveLayoutConfig copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Boolean bool) {
        return new ECLiveLayoutConfig(num, num2, num3, num4, num5, num6, num7, num8, num9, num10, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECLiveLayoutConfig)) {
            return false;
        }
        ECLiveLayoutConfig eCLiveLayoutConfig = (ECLiveLayoutConfig) obj;
        return Intrinsics.areEqual(this.topMargin, eCLiveLayoutConfig.topMargin) && Intrinsics.areEqual(this.bottomMargin, eCLiveLayoutConfig.bottomMargin) && Intrinsics.areEqual(this.leftMargin, eCLiveLayoutConfig.leftMargin) && Intrinsics.areEqual(this.rightMargin, eCLiveLayoutConfig.rightMargin) && Intrinsics.areEqual(this.topPadding, eCLiveLayoutConfig.topPadding) && Intrinsics.areEqual(this.bottomPadding, eCLiveLayoutConfig.bottomPadding) && Intrinsics.areEqual(this.leftPadding, eCLiveLayoutConfig.leftPadding) && Intrinsics.areEqual(this.rightPadding, eCLiveLayoutConfig.rightPadding) && Intrinsics.areEqual(this.width, eCLiveLayoutConfig.width) && Intrinsics.areEqual(this.height, eCLiveLayoutConfig.height) && Intrinsics.areEqual(this.widthSelfAdapt, eCLiveLayoutConfig.widthSelfAdapt);
    }

    public int hashCode() {
        Integer num = this.topMargin;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.bottomMargin;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.leftMargin;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.rightMargin;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.topPadding;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.bottomPadding;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.leftPadding;
        int iHashCode7 = (iHashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.rightPadding;
        int iHashCode8 = (iHashCode7 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.width;
        int iHashCode9 = (iHashCode8 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.height;
        int iHashCode10 = (iHashCode9 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Boolean bool = this.widthSelfAdapt;
        return iHashCode10 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "ECLiveLayoutConfig(topMargin=" + this.topMargin + ", bottomMargin=" + this.bottomMargin + ", leftMargin=" + this.leftMargin + ", rightMargin=" + this.rightMargin + ", topPadding=" + this.topPadding + ", bottomPadding=" + this.bottomPadding + ", leftPadding=" + this.leftPadding + ", rightPadding=" + this.rightPadding + ", width=" + this.width + ", height=" + this.height + ", widthSelfAdapt=" + this.widthSelfAdapt + ')';
    }

    public final Integer getBottomMargin() {
        return this.bottomMargin;
    }

    public final Integer getBottomPadding() {
        return this.bottomPadding;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getLeftMargin() {
        return this.leftMargin;
    }

    public final Integer getLeftPadding() {
        return this.leftPadding;
    }

    public final Integer getRightMargin() {
        return this.rightMargin;
    }

    public final Integer getRightPadding() {
        return this.rightPadding;
    }

    public final Integer getTopMargin() {
        return this.topMargin;
    }

    public final Integer getTopPadding() {
        return this.topPadding;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final Boolean getWidthSelfAdapt() {
        return this.widthSelfAdapt;
    }

    public ECLiveLayoutConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public ECLiveLayoutConfig(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Boolean bool) {
        this.topMargin = num;
        this.bottomMargin = num2;
        this.leftMargin = num3;
        this.rightMargin = num4;
        this.topPadding = num5;
        this.bottomPadding = num6;
        this.leftPadding = num7;
        this.rightPadding = num8;
        this.width = num9;
        this.height = num10;
        this.widthSelfAdapt = bool;
    }
}
