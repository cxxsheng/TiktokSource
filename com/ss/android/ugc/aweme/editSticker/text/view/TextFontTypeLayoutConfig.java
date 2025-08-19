package com.ss.android.ugc.aweme.editSticker.text.view;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TextFontTypeLayoutConfig {
    public final int itemHeight;
    public final int itemWidth;
    public final int marginInside;
    public final TextFontDrawableConfig normalDrawableConfig;
    public final int paddingEnd;
    public final int paddingStart;
    public final TextFontDrawableConfig selectedDrawableConfig;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.itemWidth), Integer.valueOf(this.itemHeight), this.selectedDrawableConfig, this.normalDrawableConfig, Integer.valueOf(this.paddingStart), Integer.valueOf(this.paddingEnd), Integer.valueOf(this.marginInside)};
    }

    public final TextFontTypeLayoutConfig copy(int i, int i2, TextFontDrawableConfig selectedDrawableConfig, TextFontDrawableConfig normalDrawableConfig, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(selectedDrawableConfig, "selectedDrawableConfig");
        Intrinsics.checkNotNullParameter(normalDrawableConfig, "normalDrawableConfig");
        return new TextFontTypeLayoutConfig(i, i2, selectedDrawableConfig, normalDrawableConfig, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextFontTypeLayoutConfig) {
            return CheckNpe.checkEqual(((TextFontTypeLayoutConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextFontTypeLayoutConfig:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getItemHeight() {
        return this.itemHeight;
    }

    public final int getItemWidth() {
        return this.itemWidth;
    }

    public final int getMarginInside() {
        return this.marginInside;
    }

    public final TextFontDrawableConfig getNormalDrawableConfig() {
        return this.normalDrawableConfig;
    }

    public final int getPaddingEnd() {
        return this.paddingEnd;
    }

    public final int getPaddingStart() {
        return this.paddingStart;
    }

    public final TextFontDrawableConfig getSelectedDrawableConfig() {
        return this.selectedDrawableConfig;
    }

    public TextFontTypeLayoutConfig(int i, int i2, TextFontDrawableConfig selectedDrawableConfig, TextFontDrawableConfig normalDrawableConfig, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(selectedDrawableConfig, "selectedDrawableConfig");
        Intrinsics.checkNotNullParameter(normalDrawableConfig, "normalDrawableConfig");
        this.itemWidth = i;
        this.itemHeight = i2;
        this.selectedDrawableConfig = selectedDrawableConfig;
        this.normalDrawableConfig = normalDrawableConfig;
        this.paddingStart = i3;
        this.paddingEnd = i4;
        this.marginInside = i5;
    }
}
