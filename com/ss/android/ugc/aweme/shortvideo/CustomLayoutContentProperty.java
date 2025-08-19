package com.ss.android.ugc.aweme.shortvideo;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes5.dex */
public final class CustomLayoutContentProperty {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CustomLayoutContentProperty) {
            return CheckNpe.checkEqual(((CustomLayoutContentProperty) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CustomLayoutContentProperty:%s,%s,%s,%s", LIZ());
    }

    public final float getHeight() {
        return this.LIZIZ;
    }

    public final float getY() {
        return this.LIZLLL;
    }

    public CustomLayoutContentProperty(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
