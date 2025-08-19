package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class IconTextSegment implements Serializable {

    @SerializedName("gradient_colors")
    public final List<String> gradientColors;

    @SerializedName("gradient_corner_radius")
    public final Float gradientCornerRadius;

    @SerializedName("label_margin")
    public final List<Float> labelMargin;

    @SerializedName("label_padding")
    public final List<Float> labelPadding;

    @SerializedName("segments")
    public final List<IconText> segments;

    @SerializedName("text_label_stroke_color")
    public final String textLabelStrokeColor;

    @SerializedName("text_label_stroke_width")
    public final Float textLabelStrokeWidth;

    public final IconTextSegment copy(List<IconText> list, List<String> list2, Float f, List<Float> list3, List<Float> list4, Float f2, String str) {
        return new IconTextSegment(list, list2, f, list3, list4, f2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconTextSegment)) {
            return false;
        }
        IconTextSegment iconTextSegment = (IconTextSegment) obj;
        return Intrinsics.areEqual(this.segments, iconTextSegment.segments) && Intrinsics.areEqual(this.gradientColors, iconTextSegment.gradientColors) && Intrinsics.areEqual((Object) this.gradientCornerRadius, (Object) iconTextSegment.gradientCornerRadius) && Intrinsics.areEqual(this.labelPadding, iconTextSegment.labelPadding) && Intrinsics.areEqual(this.labelMargin, iconTextSegment.labelMargin) && Intrinsics.areEqual((Object) this.textLabelStrokeWidth, (Object) iconTextSegment.textLabelStrokeWidth) && Intrinsics.areEqual(this.textLabelStrokeColor, iconTextSegment.textLabelStrokeColor);
    }

    public int hashCode() {
        List<IconText> list = this.segments;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.gradientColors;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Float f = this.gradientCornerRadius;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        List<Float> list3 = this.labelPadding;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Float> list4 = this.labelMargin;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Float f2 = this.textLabelStrokeWidth;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str = this.textLabelStrokeColor;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconTextSegment(segments=");
        sb.append(this.segments);
        sb.append(", gradientColors=");
        sb.append(this.gradientColors);
        sb.append(", gradientCornerRadius=");
        sb.append(this.gradientCornerRadius);
        sb.append(", labelPadding=");
        sb.append(this.labelPadding);
        sb.append(", labelMargin=");
        sb.append(this.labelMargin);
        sb.append(", textLabelStrokeWidth=");
        sb.append(this.textLabelStrokeWidth);
        sb.append(", textLabelStrokeColor=");
        sb.append(this.textLabelStrokeColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getGradientColors() {
        return this.gradientColors;
    }

    public final Float getGradientCornerRadius() {
        return this.gradientCornerRadius;
    }

    public final List<Float> getLabelMargin() {
        return this.labelMargin;
    }

    public final List<Float> getLabelPadding() {
        return this.labelPadding;
    }

    public final List<IconText> getSegments() {
        return this.segments;
    }

    public final String getTextLabelStrokeColor() {
        return this.textLabelStrokeColor;
    }

    public final Float getTextLabelStrokeWidth() {
        return this.textLabelStrokeWidth;
    }

    public IconTextSegment() {
        this(null, null, null, null, null, null, null);
    }

    public IconTextSegment(List<IconText> list, List<String> list2, Float f, List<Float> list3, List<Float> list4, Float f2, String str) {
        this.segments = list;
        this.gradientColors = list2;
        this.gradientCornerRadius = f;
        this.labelPadding = list3;
        this.labelMargin = list4;
        this.textLabelStrokeWidth = f2;
        this.textLabelStrokeColor = str;
    }
}
