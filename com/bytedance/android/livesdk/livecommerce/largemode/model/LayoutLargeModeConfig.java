package com.bytedance.android.livesdk.livecommerce.largemode.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LayoutLargeModeConfig implements Serializable {

    @SerializedName("bottom_margin")
    public final Integer bottomMargin;

    @SerializedName("bottom_padding")
    public final Integer bottomPadding;

    @SerializedName("drawable_scale")
    public final Float drawableScale;

    @SerializedName("height")
    public final LayoutSizeLargeModeConfig heightConfig;

    @SerializedName("left_margin")
    public final Integer leftMargin;

    @SerializedName("left_padding")
    public final Integer leftPadding;

    @SerializedName("radius")
    public final Integer radius;

    @SerializedName("right_margin")
    public final Integer rightMargin;

    @SerializedName("right_padding")
    public final Integer rightPadding;

    @SerializedName("top_margin")
    public final Integer topMargin;

    @SerializedName("top_padding")
    public final Integer topPadding;

    @SerializedName("width")
    public final LayoutSizeLargeModeConfig widthConfig;

    public final LayoutLargeModeConfig copy(LayoutSizeLargeModeConfig layoutSizeLargeModeConfig, LayoutSizeLargeModeConfig layoutSizeLargeModeConfig2, Float f, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9) {
        return new LayoutLargeModeConfig(layoutSizeLargeModeConfig, layoutSizeLargeModeConfig2, f, num, num2, num3, num4, num5, num6, num7, num8, num9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayoutLargeModeConfig)) {
            return false;
        }
        LayoutLargeModeConfig layoutLargeModeConfig = (LayoutLargeModeConfig) obj;
        return Intrinsics.areEqual(this.widthConfig, layoutLargeModeConfig.widthConfig) && Intrinsics.areEqual(this.heightConfig, layoutLargeModeConfig.heightConfig) && Intrinsics.areEqual((Object) this.drawableScale, (Object) layoutLargeModeConfig.drawableScale) && Intrinsics.areEqual(this.leftMargin, layoutLargeModeConfig.leftMargin) && Intrinsics.areEqual(this.rightMargin, layoutLargeModeConfig.rightMargin) && Intrinsics.areEqual(this.topMargin, layoutLargeModeConfig.topMargin) && Intrinsics.areEqual(this.bottomMargin, layoutLargeModeConfig.bottomMargin) && Intrinsics.areEqual(this.leftPadding, layoutLargeModeConfig.leftPadding) && Intrinsics.areEqual(this.rightPadding, layoutLargeModeConfig.rightPadding) && Intrinsics.areEqual(this.topPadding, layoutLargeModeConfig.topPadding) && Intrinsics.areEqual(this.bottomPadding, layoutLargeModeConfig.bottomPadding) && Intrinsics.areEqual(this.radius, layoutLargeModeConfig.radius);
    }

    public int hashCode() {
        LayoutSizeLargeModeConfig layoutSizeLargeModeConfig = this.widthConfig;
        int iHashCode = (layoutSizeLargeModeConfig == null ? 0 : layoutSizeLargeModeConfig.hashCode()) * 31;
        LayoutSizeLargeModeConfig layoutSizeLargeModeConfig2 = this.heightConfig;
        int iHashCode2 = (iHashCode + (layoutSizeLargeModeConfig2 == null ? 0 : layoutSizeLargeModeConfig2.hashCode())) * 31;
        Float f = this.drawableScale;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.leftMargin;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.rightMargin;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.topMargin;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.bottomMargin;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.leftPadding;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.rightPadding;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.topPadding;
        int iHashCode10 = (iHashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.bottomPadding;
        int iHashCode11 = (iHashCode10 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.radius;
        return iHashCode11 + (num9 != null ? num9.hashCode() : 0);
    }

    public String toString() {
        return "LayoutLargeModeConfig(widthConfig=" + this.widthConfig + ", heightConfig=" + this.heightConfig + ", drawableScale=" + this.drawableScale + ", leftMargin=" + this.leftMargin + ", rightMargin=" + this.rightMargin + ", topMargin=" + this.topMargin + ", bottomMargin=" + this.bottomMargin + ", leftPadding=" + this.leftPadding + ", rightPadding=" + this.rightPadding + ", topPadding=" + this.topPadding + ", bottomPadding=" + this.bottomPadding + ", radius=" + this.radius + ')';
    }

    public final Integer getBottomMargin() {
        return this.bottomMargin;
    }

    public final Integer getBottomPadding() {
        return this.bottomPadding;
    }

    public final Float getDrawableScale() {
        return this.drawableScale;
    }

    public final LayoutSizeLargeModeConfig getHeightConfig() {
        return this.heightConfig;
    }

    public final Integer getLeftMargin() {
        return this.leftMargin;
    }

    public final Integer getLeftPadding() {
        return this.leftPadding;
    }

    public final Integer getRadius() {
        return this.radius;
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

    public final LayoutSizeLargeModeConfig getWidthConfig() {
        return this.widthConfig;
    }

    public LayoutLargeModeConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public LayoutLargeModeConfig(LayoutSizeLargeModeConfig layoutSizeLargeModeConfig, LayoutSizeLargeModeConfig layoutSizeLargeModeConfig2, Float f, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9) {
        this.widthConfig = layoutSizeLargeModeConfig;
        this.heightConfig = layoutSizeLargeModeConfig2;
        this.drawableScale = f;
        this.leftMargin = num;
        this.rightMargin = num2;
        this.topMargin = num3;
        this.bottomMargin = num4;
        this.leftPadding = num5;
        this.rightPadding = num6;
        this.topPadding = num7;
        this.bottomPadding = num8;
        this.radius = num9;
    }
}
