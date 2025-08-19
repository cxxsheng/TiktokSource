package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TagUiParams implements Serializable {

    @SerializedName("background_colors")
    public final List<String> backgroundColors;

    @SerializedName("black_theme")
    public final TagUiParams blackTheme;

    @SerializedName("break_mode")
    public final int breakMode;

    @SerializedName("break_priority")
    public final int breakPriority;

    @SerializedName("content_color")
    public final String contentColor;

    @SerializedName("corner_radius")
    public final Integer cornerRadius;

    @SerializedName("font_size")
    public final Integer fontSize;

    @SerializedName("font_weight")
    public final Integer fontWeight;

    @SerializedName("gradient_orientation")
    public final Integer gradientOrientation;

    @SerializedName("margin")
    public final List<Integer> margin;

    @SerializedName("padding")
    public final List<Integer> padding;

    @SerializedName("stroke_color")
    public final String strokeColor;

    @SerializedName("stroke_width")
    public final Float strokeWidth;

    public final TagUiParams copy(Integer num, Integer num2, List<Integer> list, List<Integer> list2, List<String> list3, Integer num3, Integer num4, Float f, String str, String str2, int i, int i2, TagUiParams tagUiParams) {
        return new TagUiParams(num, num2, list, list2, list3, num3, num4, f, str, str2, i, i2, tagUiParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagUiParams)) {
            return false;
        }
        TagUiParams tagUiParams = (TagUiParams) obj;
        return Intrinsics.areEqual(this.fontSize, tagUiParams.fontSize) && Intrinsics.areEqual(this.fontWeight, tagUiParams.fontWeight) && Intrinsics.areEqual(this.padding, tagUiParams.padding) && Intrinsics.areEqual(this.margin, tagUiParams.margin) && Intrinsics.areEqual(this.backgroundColors, tagUiParams.backgroundColors) && Intrinsics.areEqual(this.gradientOrientation, tagUiParams.gradientOrientation) && Intrinsics.areEqual(this.cornerRadius, tagUiParams.cornerRadius) && Intrinsics.areEqual((Object) this.strokeWidth, (Object) tagUiParams.strokeWidth) && Intrinsics.areEqual(this.strokeColor, tagUiParams.strokeColor) && Intrinsics.areEqual(this.contentColor, tagUiParams.contentColor) && this.breakMode == tagUiParams.breakMode && this.breakPriority == tagUiParams.breakPriority && Intrinsics.areEqual(this.blackTheme, tagUiParams.blackTheme);
    }

    public int hashCode() {
        Integer num = this.fontSize;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.fontWeight;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<Integer> list = this.padding;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.margin;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.backgroundColors;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num3 = this.gradientOrientation;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.cornerRadius;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Float f = this.strokeWidth;
        int iHashCode8 = (iHashCode7 + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.strokeColor;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentColor;
        int iHashCode10 = (((((iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.breakMode) * 31) + this.breakPriority) * 31;
        TagUiParams tagUiParams = this.blackTheme;
        return iHashCode10 + (tagUiParams != null ? tagUiParams.hashCode() : 0);
    }

    public String toString() {
        return "TagUiParams(fontSize=" + this.fontSize + ", fontWeight=" + this.fontWeight + ", padding=" + this.padding + ", margin=" + this.margin + ", backgroundColors=" + this.backgroundColors + ", gradientOrientation=" + this.gradientOrientation + ", cornerRadius=" + this.cornerRadius + ", strokeWidth=" + this.strokeWidth + ", strokeColor=" + this.strokeColor + ", contentColor=" + this.contentColor + ", breakMode=" + this.breakMode + ", breakPriority=" + this.breakPriority + ", blackTheme=" + this.blackTheme + ')';
    }

    public final List<String> getBackgroundColors() {
        return this.backgroundColors;
    }

    public final TagUiParams getBlackTheme() {
        return this.blackTheme;
    }

    public final int getBreakMode() {
        return this.breakMode;
    }

    public final int getBreakPriority() {
        return this.breakPriority;
    }

    public final String getContentColor() {
        return this.contentColor;
    }

    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    public final Integer getFontSize() {
        return this.fontSize;
    }

    public final Integer getFontWeight() {
        return this.fontWeight;
    }

    public final Integer getGradientOrientation() {
        return this.gradientOrientation;
    }

    public final List<Integer> getMargin() {
        return this.margin;
    }

    public final List<Integer> getPadding() {
        return this.padding;
    }

    public final String getStrokeColor() {
        return this.strokeColor;
    }

    public final Float getStrokeWidth() {
        return this.strokeWidth;
    }

    public TagUiParams() {
        this(0, 0, null, null, null, null, null, null, "", "", RateTagBreakMode.BREAK_MODE_END.getMode(), 0, null);
    }

    public TagUiParams(Integer num, Integer num2, List<Integer> list, List<Integer> list2, List<String> list3, Integer num3, Integer num4, Float f, String str, String str2, int i, int i2, TagUiParams tagUiParams) {
        this.fontSize = num;
        this.fontWeight = num2;
        this.padding = list;
        this.margin = list2;
        this.backgroundColors = list3;
        this.gradientOrientation = num3;
        this.cornerRadius = num4;
        this.strokeWidth = f;
        this.strokeColor = str;
        this.contentColor = str2;
        this.breakMode = i;
        this.breakPriority = i2;
        this.blackTheme = tagUiParams;
    }
}
