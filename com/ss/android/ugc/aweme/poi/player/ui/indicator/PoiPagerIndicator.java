package com.ss.android.ugc.aweme.poi.player.ui.indicator;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes48.dex */
public final class PoiPagerIndicator {
    public int indicatorColor;
    public float indicatorRadius;
    public int indicatorSelectedColor;
    public float indicatorSelectedSize;
    public float indicatorSize;
    public float indicatorSpacing;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.indicatorColor), Integer.valueOf(this.indicatorSelectedColor), Float.valueOf(this.indicatorSize), Float.valueOf(this.indicatorSelectedSize), Float.valueOf(this.indicatorRadius), Float.valueOf(this.indicatorSpacing)};
    }

    public final PoiPagerIndicator copy(int i, int i2, float f, float f2, float f3, float f4) {
        return new PoiPagerIndicator(i, i2, f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiPagerIndicator) {
            return CheckNpe.checkEqual(((PoiPagerIndicator) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiPagerIndicator:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getIndicatorColor() {
        return this.indicatorColor;
    }

    public final float getIndicatorRadius() {
        return this.indicatorRadius;
    }

    public final int getIndicatorSelectedColor() {
        return this.indicatorSelectedColor;
    }

    public final float getIndicatorSelectedSize() {
        return this.indicatorSelectedSize;
    }

    public final float getIndicatorSize() {
        return this.indicatorSize;
    }

    public final float getIndicatorSpacing() {
        return this.indicatorSpacing;
    }

    public final void setIndicatorColor(int i) {
        this.indicatorColor = i;
    }

    public final void setIndicatorRadius(float f) {
        this.indicatorRadius = f;
    }

    public final void setIndicatorSelectedColor(int i) {
        this.indicatorSelectedColor = i;
    }

    public final void setIndicatorSelectedSize(float f) {
        this.indicatorSelectedSize = f;
    }

    public final void setIndicatorSize(float f) {
        this.indicatorSize = f;
    }

    public final void setIndicatorSpacing(float f) {
        this.indicatorSpacing = f;
    }

    public PoiPagerIndicator(int i, int i2, float f, float f2, float f3, float f4) {
        this.indicatorColor = i;
        this.indicatorSelectedColor = i2;
        this.indicatorSize = f;
        this.indicatorSelectedSize = f2;
        this.indicatorRadius = f3;
        this.indicatorSpacing = f4;
    }
}
