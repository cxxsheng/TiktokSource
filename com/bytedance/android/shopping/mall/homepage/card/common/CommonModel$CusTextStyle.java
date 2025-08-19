package com.bytedance.android.shopping.mall.homepage.card.common;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommonModel$CusTextStyle {
    public final String backgroundColor;
    public final String backgroundColorTo;
    public final String color;
    public final String colorDark;
    public final Integer fontSize;
    public final Integer fontWeight;

    public final CommonModel$CusTextStyle copy(String str, Integer num, Integer num2, String str2, String str3, String str4) {
        return new CommonModel$CusTextStyle(str, num, num2, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonModel$CusTextStyle)) {
            return false;
        }
        CommonModel$CusTextStyle commonModel$CusTextStyle = (CommonModel$CusTextStyle) obj;
        return Intrinsics.areEqual(this.color, commonModel$CusTextStyle.color) && Intrinsics.areEqual(this.fontSize, commonModel$CusTextStyle.fontSize) && Intrinsics.areEqual(this.fontWeight, commonModel$CusTextStyle.fontWeight) && Intrinsics.areEqual(this.colorDark, commonModel$CusTextStyle.colorDark) && Intrinsics.areEqual(this.backgroundColor, commonModel$CusTextStyle.backgroundColor) && Intrinsics.areEqual(this.backgroundColorTo, commonModel$CusTextStyle.backgroundColorTo);
    }

    public int hashCode() {
        String str = this.color;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.fontSize;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.fontWeight;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.colorDark;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundColor;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundColorTo;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CusTextStyle(color=");
        sb.append(this.color);
        sb.append(", fontSize=");
        sb.append(this.fontSize);
        sb.append(", fontWeight=");
        sb.append(this.fontWeight);
        sb.append(", colorDark=");
        sb.append(this.colorDark);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", backgroundColorTo=");
        sb.append(this.backgroundColorTo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBackgroundColorTo() {
        return this.backgroundColorTo;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getColorDark() {
        return this.colorDark;
    }

    public final Integer getFontSize() {
        return this.fontSize;
    }

    public final Integer getFontWeight() {
        return this.fontWeight;
    }

    public CommonModel$CusTextStyle() {
        this(null, null, null, null, null, null);
    }

    public CommonModel$CusTextStyle(String str, Integer num, Integer num2, String str2, String str3, String str4) {
        this.color = str;
        this.fontSize = num;
        this.fontWeight = num2;
        this.colorDark = str2;
        this.backgroundColor = str3;
        this.backgroundColorTo = str4;
    }
}
