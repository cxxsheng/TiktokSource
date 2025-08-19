package com.ss.android.ugc.aweme.familiar.canvas;

import X.C750880TQt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.JvmStatic;

/* loaded from: classes11.dex */
public final class CanvasGesture implements Serializable {
    public static final C750880TQt Companion = new Object() { // from class: X.0TQt
    };
    public final boolean enableGesture;
    public final boolean enableMove;
    public final boolean enableRotate;
    public final boolean enableScale;
    public final int fingerCountForMove;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableGesture), Boolean.valueOf(this.enableMove), Boolean.valueOf(this.enableScale), Boolean.valueOf(this.enableRotate), Integer.valueOf(this.fingerCountForMove)};
    }

    public final CanvasGesture copy(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        return new CanvasGesture(z, z2, z3, z4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CanvasGesture) {
            return CheckNpe.checkEqual(((CanvasGesture) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CanvasGesture:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnableGesture() {
        return this.enableGesture;
    }

    public final boolean getEnableMove() {
        return this.enableMove;
    }

    public final boolean getEnableRotate() {
        return this.enableRotate;
    }

    public final boolean getEnableScale() {
        return this.enableScale;
    }

    public final int getFingerCountForMove() {
        return this.fingerCountForMove;
    }

    public CanvasGesture() {
        this(true, true, true, true, 2);
    }

    @JvmStatic
    public static final CanvasGesture create(boolean z) {
        Companion.getClass();
        return new CanvasGesture(z, true, true, true, 2);
    }

    public CanvasGesture(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        this.enableGesture = z;
        this.enableMove = z2;
        this.enableScale = z3;
        this.enableRotate = z4;
        this.fingerCountForMove = i;
    }
}
