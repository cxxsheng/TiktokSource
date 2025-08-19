package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;

/* loaded from: classes11.dex */
public final class ImageAdjustComposer implements Slab, Serializable {
    public float resultHeight;
    public float resultWidth;
    public float scale = 1.0f;
    public int selectedRatioIndex;
    public float transX;
    public float transY;

    public final float getResultHeight() {
        return this.resultHeight;
    }

    public final float getResultWidth() {
        return this.resultWidth;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getSelectedRatioIndex() {
        return this.selectedRatioIndex;
    }

    public final float getTransX() {
        return this.transX;
    }

    public final float getTransY() {
        return this.transY;
    }

    public final void setResultHeight(float f) {
        this.resultHeight = f;
    }

    public final void setResultWidth(float f) {
        this.resultWidth = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setSelectedRatioIndex(int i) {
        this.selectedRatioIndex = i;
    }

    public final void setTransX(float f) {
        this.transX = f;
    }

    public final void setTransY(float f) {
        this.transY = f;
    }
}
