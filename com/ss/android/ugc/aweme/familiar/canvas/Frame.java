package com.ss.android.ugc.aweme.familiar.canvas;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Frame implements Serializable {
    public final float cornerRadiusValue;
    public final boolean enableCornerRadius;
    public final float height;
    public final Float originalHeight;
    public final Float originalWidth;
    public final Integer type;
    public final float width;
    public final float x;
    public float y;

    public final Frame copy(float f, float f2, float f3, float f4, boolean z, Float f5, Float f6, float f7, Integer num) {
        return new Frame(f, f2, f3, f4, z, f5, f6, f7, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Frame)) {
            return false;
        }
        Frame frame = (Frame) obj;
        return Float.compare(this.x, frame.x) == 0 && Float.compare(this.y, frame.y) == 0 && Float.compare(this.width, frame.width) == 0 && Float.compare(this.height, frame.height) == 0 && this.enableCornerRadius == frame.enableCornerRadius && Intrinsics.areEqual((Object) this.originalWidth, (Object) frame.originalWidth) && Intrinsics.areEqual((Object) this.originalHeight, (Object) frame.originalHeight) && Float.compare(this.cornerRadiusValue, frame.cornerRadiusValue) == 0 && Intrinsics.areEqual(this.type, frame.type);
    }

    public int hashCode() {
        int iFloatToIntBits = ((((((((Float.floatToIntBits(this.x) * 31) + Float.floatToIntBits(this.y)) * 31) + Float.floatToIntBits(this.width)) * 31) + Float.floatToIntBits(this.height)) * 31) + (this.enableCornerRadius ? 1231 : 1237)) * 31;
        Float f = this.originalWidth;
        int iHashCode = (iFloatToIntBits + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.originalHeight;
        int iHashCode2 = (((iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31) + Float.floatToIntBits(this.cornerRadiusValue)) * 31;
        Integer num = this.type;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Frame(x=");
        sb.append(this.x);
        sb.append(", y=");
        sb.append(this.y);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", enableCornerRadius=");
        sb.append(this.enableCornerRadius);
        sb.append(", originalWidth=");
        sb.append(this.originalWidth);
        sb.append(", originalHeight=");
        sb.append(this.originalHeight);
        sb.append(", cornerRadiusValue=");
        sb.append(this.cornerRadiusValue);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float getCornerRadiusValue() {
        return this.cornerRadiusValue;
    }

    public final boolean getEnableCornerRadius() {
        return this.enableCornerRadius;
    }

    public final float getHeight() {
        return this.height;
    }

    public final Float getOriginalHeight() {
        return this.originalHeight;
    }

    public final Float getOriginalWidth() {
        return this.originalWidth;
    }

    public final Integer getType() {
        return this.type;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public Frame(float f, float f2, float f3, float f4, boolean z, Float f5, Float f6, float f7, Integer num) {
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
        this.enableCornerRadius = z;
        this.originalWidth = f5;
        this.originalHeight = f6;
        this.cornerRadiusValue = f7;
        this.type = num;
    }
}
