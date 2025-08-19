package com.ss.android.ugc.asve.context;

import X.C705280Rel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class PreviewSize {
    public static final C705280Rel Companion = new Object() { // from class: X.0Rel
    };
    public final int height;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height)};
    }

    public final PreviewSize copy(int i, int i2) {
        return new PreviewSize(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreviewSize) {
            return CheckNpe.checkEqual(((PreviewSize) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreviewSize:%s,%s", getObjects());
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public PreviewSize(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
