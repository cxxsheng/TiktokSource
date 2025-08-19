package com.minigame.merge.miniapp.mix.loading.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class IconStyle {
    public final int bottom;
    public final int height;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.bottom), Integer.valueOf(this.height), Integer.valueOf(this.width)};
    }

    public final IconStyle copy(int i, int i2, int i3) {
        return new IconStyle(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IconStyle) {
            return CheckNpe.checkEqual(((IconStyle) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IconStyle:%s,%s,%s", getObjects());
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public IconStyle(int i, int i2, int i3) {
        this.bottom = i;
        this.height = i2;
        this.width = i3;
    }
}
