package com.bytedance.common.ultra.danmaku;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class DanmakuConfig {
    public static final int $stable = 0;
    public final int alpha;
    public final int backgroundColor;
    public final int borderColor;
    public final float borderWidth;
    public final boolean hasSpecialLine;
    public final float itemMarginBottom;
    public final float itemMarginEnd;
    public final float itemMarginStart;
    public final float itemMarginTop;
    public final float itemPaddingBottom;
    public final float itemPaddingEnd;
    public final float itemPaddingStart;
    public final float itemPaddingTop;
    public final float itemRadius;
    public final float lineHeight;
    public final float maxHeight;
    public final long scrollDuration;
    public final boolean supportSeamless;
    public final int textColor;
    public final float textLetterSpacing;
    public final float textSize;
    public final int textStrokeColor;
    public final float textStrokeWidth;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.alpha), Integer.valueOf(this.textColor), Float.valueOf(this.textSize), Integer.valueOf(this.textStrokeColor), Float.valueOf(this.textStrokeWidth), Float.valueOf(this.textLetterSpacing), Float.valueOf(this.borderWidth), Integer.valueOf(this.borderColor), Integer.valueOf(this.backgroundColor), Float.valueOf(this.itemMarginStart), Float.valueOf(this.lineHeight), Float.valueOf(this.maxHeight), Boolean.valueOf(this.hasSpecialLine), Float.valueOf(this.itemMarginTop), Float.valueOf(this.itemMarginEnd), Float.valueOf(this.itemMarginBottom), Long.valueOf(this.scrollDuration), Float.valueOf(this.itemPaddingStart), Float.valueOf(this.itemPaddingTop), Float.valueOf(this.itemPaddingEnd), Float.valueOf(this.itemPaddingBottom), Float.valueOf(this.itemRadius), Boolean.valueOf(this.supportSeamless)};
    }

    public final DanmakuConfig copy(int i, int i2, float f, int i3, float f2, float f3, float f4, int i4, int i5, float f5, float f6, float f7, boolean z, float f8, float f9, float f10, long j, float f11, float f12, float f13, float f14, float f15, boolean z2) {
        return new DanmakuConfig(i, i2, f, i3, f2, f3, f4, i4, i5, f5, f6, f7, z, f8, f9, f10, j, f11, f12, f13, f14, f15, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DanmakuConfig) {
            return CheckNpe.checkEqual(((DanmakuConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DanmakuConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getAlpha() {
        return this.alpha;
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final int getBorderColor() {
        return this.borderColor;
    }

    public final float getBorderWidth() {
        return this.borderWidth;
    }

    public final boolean getHasSpecialLine() {
        return this.hasSpecialLine;
    }

    public final float getItemMarginBottom() {
        return this.itemMarginBottom;
    }

    public final float getItemMarginEnd() {
        return this.itemMarginEnd;
    }

    public final float getItemMarginStart() {
        return this.itemMarginStart;
    }

    public final float getItemMarginTop() {
        return this.itemMarginTop;
    }

    public final float getItemPaddingBottom() {
        return this.itemPaddingBottom;
    }

    public final float getItemPaddingEnd() {
        return this.itemPaddingEnd;
    }

    public final float getItemPaddingStart() {
        return this.itemPaddingStart;
    }

    public final float getItemPaddingTop() {
        return this.itemPaddingTop;
    }

    public final float getItemRadius() {
        return this.itemRadius;
    }

    public final float getLineHeight() {
        return this.lineHeight;
    }

    public final float getMaxHeight() {
        return this.maxHeight;
    }

    public final long getScrollDuration() {
        return this.scrollDuration;
    }

    public final boolean getSupportSeamless() {
        return this.supportSeamless;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final float getTextLetterSpacing() {
        return this.textLetterSpacing;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final int getTextStrokeColor() {
        return this.textStrokeColor;
    }

    public final float getTextStrokeWidth() {
        return this.textStrokeWidth;
    }

    public final float horizontalMargin() {
        return this.itemMarginStart + this.itemMarginEnd;
    }

    public final float horizontalPadding() {
        return this.itemPaddingStart + this.itemPaddingEnd;
    }

    public final float verticalMargin() {
        return this.itemMarginTop + this.itemMarginBottom;
    }

    public final float verticalPadding() {
        return this.itemPaddingTop + this.itemPaddingBottom;
    }

    public DanmakuConfig() {
        this(128, -1, 64.0f, -65536, 2.0f, 0.0f, 5.0f, -1, 1879048447, 0.0f, 68.0f, Float.MAX_VALUE, false, 0.0f, 50.0f, 20.0f, 7000L, 10.0f, 10.0f, 10.0f, 10.0f, 50.0f, true);
    }

    public DanmakuConfig(int i, int i2, float f, int i3, float f2, float f3, float f4, int i4, int i5, float f5, float f6, float f7, boolean z, float f8, float f9, float f10, long j, float f11, float f12, float f13, float f14, float f15, boolean z2) {
        this.alpha = i;
        this.textColor = i2;
        this.textSize = f;
        this.textStrokeColor = i3;
        this.textStrokeWidth = f2;
        this.textLetterSpacing = f3;
        this.borderWidth = f4;
        this.borderColor = i4;
        this.backgroundColor = i5;
        this.itemMarginStart = f5;
        this.lineHeight = f6;
        this.maxHeight = f7;
        this.hasSpecialLine = z;
        this.itemMarginTop = f8;
        this.itemMarginEnd = f9;
        this.itemMarginBottom = f10;
        this.scrollDuration = j;
        this.itemPaddingStart = f11;
        this.itemPaddingTop = f12;
        this.itemPaddingEnd = f13;
        this.itemPaddingBottom = f14;
        this.itemRadius = f15;
        this.supportSeamless = z2;
    }
}
