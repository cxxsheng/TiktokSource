package com.bytedance.android.shopping.mall.homepage.card.common;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommonModel$CommonColorStyle {
    public final String color;
    public final String colorDark;
    public final String colorLight;

    public final CommonModel$CommonColorStyle copy(String str, String str2, String str3) {
        return new CommonModel$CommonColorStyle(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonModel$CommonColorStyle)) {
            return false;
        }
        CommonModel$CommonColorStyle commonModel$CommonColorStyle = (CommonModel$CommonColorStyle) obj;
        return Intrinsics.areEqual(this.color, commonModel$CommonColorStyle.color) && Intrinsics.areEqual(this.colorDark, commonModel$CommonColorStyle.colorDark) && Intrinsics.areEqual(this.colorLight, commonModel$CommonColorStyle.colorLight);
    }

    public int hashCode() {
        String str = this.color;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.colorDark;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.colorLight;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonColorStyle(color=");
        sb.append(this.color);
        sb.append(", colorDark=");
        sb.append(this.colorDark);
        sb.append(", colorLight=");
        sb.append(this.colorLight);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getColorDark() {
        return this.colorDark;
    }

    public final String getColorLight() {
        return this.colorLight;
    }

    public CommonModel$CommonColorStyle() {
        this(null, null, null);
    }

    public CommonModel$CommonColorStyle(String str, String str2, String str3) {
        this.color = str;
        this.colorDark = str2;
        this.colorLight = str3;
    }
}
