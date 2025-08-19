package com.dragon.reader.lib.util;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SizeF {
    public final float height;
    public final float width;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.width), Float.valueOf(this.height)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SizeF) {
            return CheckNpe.checkEqual(((SizeF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SizeF:%s,%s", LIZ());
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getWidth() {
        return this.width;
    }

    public SizeF(float f, float f2) {
        this.width = f;
        this.height = f2;
    }
}
