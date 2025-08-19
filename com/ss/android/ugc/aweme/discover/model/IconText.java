package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class IconText implements Serializable {

    @SerializedName("bg_argb")
    public final String bgArgb;

    @SerializedName("font_size")
    public final String fontSize;

    @SerializedName("frame_argb")
    public final String frameArgb;

    @SerializedName("margin_bottom")
    public final Integer marginBottom;

    @SerializedName("margin_left")
    public final Integer marginLeft;

    @SerializedName("margin_right")
    public final Integer marginRight;

    @SerializedName("margin_top")
    public final Integer marginTop;

    @SerializedName("radius")
    public final String radius;

    @SerializedName("segments")
    public final List<Segment> segments;

    public final IconText copy(List<Segment> list, Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, String str3, String str4) {
        return new IconText(list, num, num2, num3, num4, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconText)) {
            return false;
        }
        IconText iconText = (IconText) obj;
        return Intrinsics.areEqual(this.segments, iconText.segments) && Intrinsics.areEqual(this.marginLeft, iconText.marginLeft) && Intrinsics.areEqual(this.marginTop, iconText.marginTop) && Intrinsics.areEqual(this.marginRight, iconText.marginRight) && Intrinsics.areEqual(this.marginBottom, iconText.marginBottom) && Intrinsics.areEqual(this.frameArgb, iconText.frameArgb) && Intrinsics.areEqual(this.bgArgb, iconText.bgArgb) && Intrinsics.areEqual(this.radius, iconText.radius) && Intrinsics.areEqual(this.fontSize, iconText.fontSize);
    }

    public int hashCode() {
        List<Segment> list = this.segments;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.marginLeft;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.marginTop;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.marginRight;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.marginBottom;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.frameArgb;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bgArgb;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.radius;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fontSize;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconText(segments=");
        sb.append(this.segments);
        sb.append(", marginLeft=");
        sb.append(this.marginLeft);
        sb.append(", marginTop=");
        sb.append(this.marginTop);
        sb.append(", marginRight=");
        sb.append(this.marginRight);
        sb.append(", marginBottom=");
        sb.append(this.marginBottom);
        sb.append(", frameArgb=");
        sb.append(this.frameArgb);
        sb.append(", bgArgb=");
        sb.append(this.bgArgb);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(", fontSize=");
        sb.append(this.fontSize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgArgb() {
        return this.bgArgb;
    }

    public final String getFontSize() {
        return this.fontSize;
    }

    public final String getFrameArgb() {
        return this.frameArgb;
    }

    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    public final Integer getMarginLeft() {
        return this.marginLeft;
    }

    public final Integer getMarginRight() {
        return this.marginRight;
    }

    public final Integer getMarginTop() {
        return this.marginTop;
    }

    public final String getRadius() {
        return this.radius;
    }

    public final List<Segment> getSegments() {
        return this.segments;
    }

    public IconText() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public IconText(List<Segment> list, Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, String str3, String str4) {
        this.segments = list;
        this.marginLeft = num;
        this.marginTop = num2;
        this.marginRight = num3;
        this.marginBottom = num4;
        this.frameArgb = str;
        this.bgArgb = str2;
        this.radius = str3;
        this.fontSize = str4;
    }
}
