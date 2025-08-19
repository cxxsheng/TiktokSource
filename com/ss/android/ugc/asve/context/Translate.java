package com.ss.android.ugc.asve.context;

import X.C697060RFt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class Translate {
    public static final C697060RFt Companion = new Object() { // from class: X.0RFt
    };
    public final int translateX;
    public final int translateY;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.translateX), Integer.valueOf(this.translateY)};
    }

    public final Translate copy(int i, int i2) {
        return new Translate(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Translate) {
            return CheckNpe.checkEqual(((Translate) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Translate:%s,%s", getObjects());
    }

    public final int getTranslateX() {
        return this.translateX;
    }

    public final int getTranslateY() {
        return this.translateY;
    }

    public Translate(int i, int i2) {
        this.translateX = i;
        this.translateY = i2;
    }
}
