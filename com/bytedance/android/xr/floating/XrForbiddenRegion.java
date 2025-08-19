package com.bytedance.android.xr.floating;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class XrForbiddenRegion {
    public float fromHeight;
    public boolean isLeft;
    public boolean isRight;
    public float toHeight;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isLeft), Boolean.valueOf(this.isRight), Float.valueOf(this.fromHeight), Float.valueOf(this.toHeight)};
    }

    public final XrForbiddenRegion copy(boolean z, boolean z2, float f, float f2) {
        return new XrForbiddenRegion(z, z2, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XrForbiddenRegion) {
            return CheckNpe.checkEqual(((XrForbiddenRegion) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XrForbiddenRegion:%s,%s,%s,%s", getObjects());
    }

    public final float getFromHeight() {
        return this.fromHeight;
    }

    public final float getToHeight() {
        return this.toHeight;
    }

    public final boolean isLeft() {
        return this.isLeft;
    }

    public final boolean isRight() {
        return this.isRight;
    }

    public final void setFromHeight(float f) {
        this.fromHeight = f;
    }

    public final void setLeft(boolean z) {
        this.isLeft = z;
    }

    public final void setRight(boolean z) {
        this.isRight = z;
    }

    public final void setToHeight(float f) {
        this.toHeight = f;
    }

    public XrForbiddenRegion(boolean z, boolean z2, float f, float f2) {
        this.isLeft = z;
        this.isRight = z2;
        this.fromHeight = f;
        this.toHeight = f2;
    }
}
