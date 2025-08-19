package com.minigame.merge.miniapp.mix.loading.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class TextStyle {
    public final int bottom;
    public final String color;
    public final int fontSize;
    public final int height;
    public final int lineHeight;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.bottom), this.color, Integer.valueOf(this.fontSize), Integer.valueOf(this.height), Integer.valueOf(this.lineHeight), Integer.valueOf(this.width)};
    }

    public final TextStyle copy(int i, String color, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(color, "color");
        return new TextStyle(i, color, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextStyle) {
            return CheckNpe.checkEqual(((TextStyle) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextStyle:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final String getColor() {
        return this.color;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getLineHeight() {
        return this.lineHeight;
    }

    public final int getWidth() {
        return this.width;
    }

    public TextStyle(int i, String color, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.bottom = i;
        this.color = color;
        this.fontSize = i2;
        this.height = i3;
        this.lineHeight = i4;
        this.width = i5;
    }
}
