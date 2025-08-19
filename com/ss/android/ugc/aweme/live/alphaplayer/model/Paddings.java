package com.ss.android.ugc.aweme.live.alphaplayer.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes44.dex */
public final class Paddings {
    public final int bottom;
    public final int left;
    public final int right;
    public final int top;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.left), Integer.valueOf(this.right), Integer.valueOf(this.top), Integer.valueOf(this.bottom)};
    }

    public final Paddings copy(int i, int i2, int i3, int i4) {
        return new Paddings(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Paddings) {
            return CheckNpe.checkEqual(((Paddings) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Paddings:%s,%s,%s,%s", getObjects());
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getRight() {
        return this.right;
    }

    public final int getTop() {
        return this.top;
    }

    public Paddings(int i, int i2, int i3, int i4) {
        this.left = i;
        this.right = i2;
        this.top = i3;
        this.bottom = i4;
    }
}
