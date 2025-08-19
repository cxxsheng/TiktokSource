package com.bytedance.android.shopping.mall.homepage.card.common;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommonModel$LayoutStyle {
    public Integer bottom;
    public final Integer height;
    public final Integer left;
    public final Double radius;
    public final Integer right;
    public final Integer top;
    public final Integer width;

    public final CommonModel$LayoutStyle copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Double d) {
        return new CommonModel$LayoutStyle(num, num2, num3, num4, num5, num6, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonModel$LayoutStyle)) {
            return false;
        }
        CommonModel$LayoutStyle commonModel$LayoutStyle = (CommonModel$LayoutStyle) obj;
        return Intrinsics.areEqual(this.top, commonModel$LayoutStyle.top) && Intrinsics.areEqual(this.bottom, commonModel$LayoutStyle.bottom) && Intrinsics.areEqual(this.left, commonModel$LayoutStyle.left) && Intrinsics.areEqual(this.right, commonModel$LayoutStyle.right) && Intrinsics.areEqual(this.width, commonModel$LayoutStyle.width) && Intrinsics.areEqual(this.height, commonModel$LayoutStyle.height) && Intrinsics.areEqual((Object) this.radius, (Object) commonModel$LayoutStyle.radius);
    }

    public int hashCode() {
        Integer num = this.top;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.bottom;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.left;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.right;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.width;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.height;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Double d = this.radius;
        return iHashCode6 + (d != null ? d.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutStyle(top=");
        sb.append(this.top);
        sb.append(", bottom=");
        sb.append(this.bottom);
        sb.append(", left=");
        sb.append(this.left);
        sb.append(", right=");
        sb.append(this.right);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBottom() {
        return this.bottom;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getLeft() {
        return this.left;
    }

    public final Double getRadius() {
        return this.radius;
    }

    public final Integer getRight() {
        return this.right;
    }

    public final Integer getTop() {
        return this.top;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public CommonModel$LayoutStyle() {
        this(null, null, null, null, null, null, null);
    }

    public final void setBottom(Integer num) {
        this.bottom = num;
    }

    public CommonModel$LayoutStyle(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Double d) {
        this.top = num;
        this.bottom = num2;
        this.left = num3;
        this.right = num4;
        this.width = num5;
        this.height = num6;
        this.radius = d;
    }
}
