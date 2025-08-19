package com.ss.android.ugc.aweme.editSticker.text.view;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes24.dex */
public final class TextFontDrawableConfig {
    public final int bgRadius;
    public final int fillResColor;
    public final int strokeResColor;
    public final int strokeWidth;
    public final int textColor;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.strokeResColor), Integer.valueOf(this.fillResColor), Integer.valueOf(this.strokeWidth), Integer.valueOf(this.bgRadius), Integer.valueOf(this.textColor)};
    }

    public final TextFontDrawableConfig copy(int i, int i2, int i3, int i4, int i5) {
        return new TextFontDrawableConfig(i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextFontDrawableConfig) {
            return CheckNpe.checkEqual(((TextFontDrawableConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextFontDrawableConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getBgRadius() {
        return this.bgRadius;
    }

    public final int getFillResColor() {
        return this.fillResColor;
    }

    public final int getStrokeResColor() {
        return this.strokeResColor;
    }

    public final int getStrokeWidth() {
        return this.strokeWidth;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public TextFontDrawableConfig() {
        this(0, 0, 0, 0, 0);
    }

    public TextFontDrawableConfig(int i, int i2, int i3, int i4, int i5) {
        this.strokeResColor = i;
        this.fillResColor = i2;
        this.strokeWidth = i3;
        this.bgRadius = i4;
        this.textColor = i5;
    }
}
