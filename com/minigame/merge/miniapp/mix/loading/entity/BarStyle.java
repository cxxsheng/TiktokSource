package com.minigame.merge.miniapp.mix.loading.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BarStyle {
    public final String backgroundColor;
    public final int bottom;
    public final int height;
    public final int padding;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{this.backgroundColor, Integer.valueOf(this.bottom), Integer.valueOf(this.height), Integer.valueOf(this.padding), Integer.valueOf(this.width)};
    }

    public final BarStyle copy(String backgroundColor, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        return new BarStyle(backgroundColor, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BarStyle) {
            return CheckNpe.checkEqual(((BarStyle) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BarStyle:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getPadding() {
        return this.padding;
    }

    public final int getWidth() {
        return this.width;
    }

    public BarStyle(String backgroundColor, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        this.backgroundColor = backgroundColor;
        this.bottom = i;
        this.height = i2;
        this.padding = i3;
        this.width = i4;
    }
}
