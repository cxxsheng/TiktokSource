package com.bytedance.cloudplay.common.render;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CapCutSharpen extends ProcessorType {
    public final float brightness;
    public final float contrast;
    public final float sharpness;

    public final CapCutSharpen copy(float f, float f2, float f3) {
        return new CapCutSharpen(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapCutSharpen)) {
            return false;
        }
        CapCutSharpen capCutSharpen = (CapCutSharpen) obj;
        return Intrinsics.areEqual((Object) Float.valueOf(this.sharpness), (Object) Float.valueOf(capCutSharpen.sharpness)) && Intrinsics.areEqual((Object) Float.valueOf(this.contrast), (Object) Float.valueOf(capCutSharpen.contrast)) && Intrinsics.areEqual((Object) Float.valueOf(this.brightness), (Object) Float.valueOf(capCutSharpen.brightness));
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.sharpness) * 31) + Float.floatToIntBits(this.contrast)) * 31) + Float.floatToIntBits(this.brightness);
    }

    public final float getBrightness() {
        return this.brightness;
    }

    public final float getContrast() {
        return this.contrast;
    }

    public final float getSharpness() {
        return this.sharpness;
    }

    public CapCutSharpen() {
        this(0.5f, 1.0f, 0.0f);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sharpen(sharpness=");
        sb.append(this.sharpness);
        sb.append(", contrast=");
        sb.append(this.contrast);
        sb.append(", brightness=");
        sb.append(this.brightness);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CapCutSharpen(float f, float f2, float f3) {
        this.sharpness = f;
        this.contrast = f2;
        this.brightness = f3;
    }
}
