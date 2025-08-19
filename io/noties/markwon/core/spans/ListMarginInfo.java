package io.noties.markwon.core.spans;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes46.dex */
public final class ListMarginInfo {
    public final int bulletDotOffset;
    public final int dotDiameter;
    public final int listMargin;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.dotDiameter), Integer.valueOf(this.bulletDotOffset), Integer.valueOf(this.listMargin)};
    }

    public final ListMarginInfo copy(int i, int i2, int i3) {
        return new ListMarginInfo(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ListMarginInfo) {
            return CheckNpe.checkEqual(((ListMarginInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ListMarginInfo:%s,%s,%s", getObjects());
    }

    public final int getBulletDotOffset() {
        return this.bulletDotOffset;
    }

    public final int getDotDiameter() {
        return this.dotDiameter;
    }

    public final int getListMargin() {
        return this.listMargin;
    }

    public ListMarginInfo(int i, int i2, int i3) {
        this.dotDiameter = i;
        this.bulletDotOffset = i2;
        this.listMargin = i3;
    }
}
