package com.bytedance.android.shopping.anchorv4.components;

import X.C323790Cfu;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Frame implements Serializable {
    public static final C323790Cfu Companion = new Object() { // from class: X.0Cfu
    };

    @SerializedName("align_type")
    public final Integer alignType;
    public final Integer direction;
    public final Integer height;

    @SerializedName("horizontal_offset")
    public final Integer horizontalOffset;

    @SerializedName("vertical_offset")
    public final Integer verticalOffset;
    public final Integer width;

    public final Frame copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        return new Frame(num, num2, num3, num4, num5, num6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Frame)) {
            return false;
        }
        Frame frame = (Frame) obj;
        return Intrinsics.areEqual(this.width, frame.width) && Intrinsics.areEqual(this.height, frame.height) && Intrinsics.areEqual(this.direction, frame.direction) && Intrinsics.areEqual(this.alignType, frame.alignType) && Intrinsics.areEqual(this.verticalOffset, frame.verticalOffset) && Intrinsics.areEqual(this.horizontalOffset, frame.horizontalOffset);
    }

    public int hashCode() {
        Integer num = this.width;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.height;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.direction;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.alignType;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.verticalOffset;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.horizontalOffset;
        return iHashCode5 + (num6 != null ? num6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Frame(width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", direction=");
        sb.append(this.direction);
        sb.append(", alignType=");
        sb.append(this.alignType);
        sb.append(", verticalOffset=");
        sb.append(this.verticalOffset);
        sb.append(", horizontalOffset=");
        sb.append(this.horizontalOffset);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAlignType() {
        return this.alignType;
    }

    public final Integer getDirection() {
        return this.direction;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getHorizontalOffset() {
        return this.horizontalOffset;
    }

    public final Integer getVerticalOffset() {
        return this.verticalOffset;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public Frame() {
        this(null, null, null, null, null, null);
    }

    public Frame(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.width = num;
        this.height = num2;
        this.direction = num3;
        this.alignType = num4;
        this.verticalOffset = num5;
        this.horizontalOffset = num6;
    }
}
