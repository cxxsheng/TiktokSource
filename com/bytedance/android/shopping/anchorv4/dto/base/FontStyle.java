package com.bytedance.android.shopping.anchorv4.dto.base;

import X.C317640CQl;
import X.C324200CgZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FontStyle implements Serializable {
    public static final C317640CQl Companion = new Object() { // from class: X.0CQl
    };

    @SerializedName("font_enum")
    public final String fontEnum;

    @SerializedName("font_family")
    public final String fontFamily;

    @SerializedName("font_size")
    public final float fontSize;

    @SerializedName("font_unit")
    public final Integer fontUnit;

    @SerializedName("font_weight")
    public final int fontWeight;

    @SerializedName("line")
    public int line;

    @SerializedName("margin")
    public final C324200CgZ margin;

    @SerializedName("text_color")
    public String textColor;

    @SerializedName("vertical_offset")
    public final Float verticalOffSet;

    public final FontStyle copy(float f, String str, int i, int i2, String str2, String str3, Float f2, C324200CgZ c324200CgZ, Integer num) {
        return new FontStyle(f, str, i, i2, str2, str3, f2, c324200CgZ, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FontStyle)) {
            return false;
        }
        FontStyle fontStyle = (FontStyle) obj;
        return Float.compare(this.fontSize, fontStyle.fontSize) == 0 && Intrinsics.areEqual(this.textColor, fontStyle.textColor) && this.fontWeight == fontStyle.fontWeight && this.line == fontStyle.line && Intrinsics.areEqual(this.fontEnum, fontStyle.fontEnum) && Intrinsics.areEqual(this.fontFamily, fontStyle.fontFamily) && Intrinsics.areEqual((Object) this.verticalOffSet, (Object) fontStyle.verticalOffSet) && Intrinsics.areEqual(this.margin, fontStyle.margin) && Intrinsics.areEqual(this.fontUnit, fontStyle.fontUnit);
    }

    public int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.fontSize) * 31;
        String str = this.textColor;
        int iHashCode = (((((iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31) + this.fontWeight) * 31) + this.line) * 31;
        String str2 = this.fontEnum;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fontFamily;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f = this.verticalOffSet;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        C324200CgZ c324200CgZ = this.margin;
        int iHashCode5 = (iHashCode4 + (c324200CgZ == null ? 0 : c324200CgZ.hashCode())) * 31;
        Integer num = this.fontUnit;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FontStyle(fontSize=");
        sb.append(this.fontSize);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", fontWeight=");
        sb.append(this.fontWeight);
        sb.append(", line=");
        sb.append(this.line);
        sb.append(", fontEnum=");
        sb.append(this.fontEnum);
        sb.append(", fontFamily=");
        sb.append(this.fontFamily);
        sb.append(", verticalOffSet=");
        sb.append(this.verticalOffSet);
        sb.append(", margin=");
        sb.append(this.margin);
        sb.append(", fontUnit=");
        sb.append(this.fontUnit);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFontEnum() {
        return this.fontEnum;
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final Integer getFontUnit() {
        return this.fontUnit;
    }

    public final int getFontWeight() {
        return this.fontWeight;
    }

    public final int getLine() {
        return this.line;
    }

    public final C324200CgZ getMargin() {
        return this.margin;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Float getVerticalOffSet() {
        return this.verticalOffSet;
    }

    public FontStyle() {
        this(13.0f, "#FF161823", 400, 1, null, null, null, null, 0);
    }

    public final void setLine(int i) {
        this.line = i;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public FontStyle(float f, String str, int i, int i2, String str2, String str3, Float f2, C324200CgZ c324200CgZ, Integer num) {
        this.fontSize = f;
        this.textColor = str;
        this.fontWeight = i;
        this.line = i2;
        this.fontEnum = str2;
        this.fontFamily = str3;
        this.verticalOffSet = f2;
        this.margin = c324200CgZ;
        this.fontUnit = num;
    }
}
