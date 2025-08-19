package com.bytedance.android.shopping.mall.homepage.card.common;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommonModel$MaskStyle {
    public final String colorFrom;
    public final String colorTo;
    public final Integer height;

    public final CommonModel$MaskStyle copy(Integer num, String colorFrom, String colorTo) {
        Intrinsics.checkNotNullParameter(colorFrom, "colorFrom");
        Intrinsics.checkNotNullParameter(colorTo, "colorTo");
        return new CommonModel$MaskStyle(num, colorFrom, colorTo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonModel$MaskStyle)) {
            return false;
        }
        CommonModel$MaskStyle commonModel$MaskStyle = (CommonModel$MaskStyle) obj;
        return Intrinsics.areEqual(this.height, commonModel$MaskStyle.height) && Intrinsics.areEqual(this.colorFrom, commonModel$MaskStyle.colorFrom) && Intrinsics.areEqual(this.colorTo, commonModel$MaskStyle.colorTo);
    }

    public int hashCode() {
        Integer num = this.height;
        return ((((num == null ? 0 : num.hashCode()) * 31) + this.colorFrom.hashCode()) * 31) + this.colorTo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaskStyle(height=");
        sb.append(this.height);
        sb.append(", colorFrom=");
        sb.append(this.colorFrom);
        sb.append(", colorTo=");
        sb.append(this.colorTo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColorFrom() {
        return this.colorFrom;
    }

    public final String getColorTo() {
        return this.colorTo;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public CommonModel$MaskStyle(Integer num, String colorFrom, String colorTo) {
        Intrinsics.checkNotNullParameter(colorFrom, "colorFrom");
        Intrinsics.checkNotNullParameter(colorTo, "colorTo");
        this.height = num;
        this.colorFrom = colorFrom;
        this.colorTo = colorTo;
    }
}
