package com.bytedance.cloudplay.common.render;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Sharpen extends ProcessorType {
    public final float ovrt;
    public final float thr;
    public final float wt;

    public final Sharpen copy(float f, float f2, float f3) {
        return new Sharpen(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Sharpen)) {
            return false;
        }
        Sharpen sharpen = (Sharpen) obj;
        return Intrinsics.areEqual((Object) Float.valueOf(this.wt), (Object) Float.valueOf(sharpen.wt)) && Intrinsics.areEqual((Object) Float.valueOf(this.thr), (Object) Float.valueOf(sharpen.thr)) && Intrinsics.areEqual((Object) Float.valueOf(this.ovrt), (Object) Float.valueOf(sharpen.ovrt));
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.wt) * 31) + Float.floatToIntBits(this.thr)) * 31) + Float.floatToIntBits(this.ovrt);
    }

    public final float getOvrt() {
        return this.ovrt;
    }

    public final float getThr() {
        return this.thr;
    }

    public final float getWt() {
        return this.wt;
    }

    public Sharpen() {
        this(4.0f, 3.0f, 0.3f);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BmfSharpen(wt=");
        sb.append(this.wt);
        sb.append(", thr=");
        sb.append(this.thr);
        sb.append(", ovrt=");
        sb.append(this.ovrt);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Sharpen(float f, float f2, float f3) {
        this.wt = f;
        this.thr = f2;
        this.ovrt = f3;
    }
}
