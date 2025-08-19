package com.bytedance.android.livesdkapi.imagerecognition;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes27.dex */
public final class ScaleConfig {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScaleConfig) {
            return CheckNpe.checkEqual(((ScaleConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScaleConfig:%s,%s,%s,%s", LIZ());
    }

    public final float getIdentifyAreaScale() {
        return this.LIZJ;
    }

    public final float getIdentifyAreaScaleThreshold() {
        return this.LIZIZ;
    }

    public final int getIdentifyAreaSizeThreshold() {
        return this.LIZLLL;
    }

    public final float getResultImageScale() {
        return this.LIZ;
    }

    public ScaleConfig(float f, float f2, float f3, int i) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = i;
    }
}
