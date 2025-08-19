package com.bytedance.android.livesdkapi.room.handler.viewinterface;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes27.dex */
public final class Rect {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Rect) {
            return CheckNpe.checkEqual(((Rect) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Rect:%s,%s,%s,%s", LIZ());
    }

    public final int getHeight() {
        return this.LIZLLL;
    }

    public final int getLeft() {
        return this.LIZ;
    }

    public final int getTop() {
        return this.LIZIZ;
    }

    public final int getWidth() {
        return this.LIZJ;
    }

    public Rect(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
