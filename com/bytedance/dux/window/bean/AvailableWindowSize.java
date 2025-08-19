package com.bytedance.dux.window.bean;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class AvailableWindowSize {
    public final float LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AvailableWindowSize) {
            return CheckNpe.checkEqual(((AvailableWindowSize) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AvailableWindowSize:%s,%s", LIZ());
    }

    public final float getHeight() {
        return this.LIZIZ;
    }

    public final float getWidth() {
        return this.LIZ;
    }

    public AvailableWindowSize(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
