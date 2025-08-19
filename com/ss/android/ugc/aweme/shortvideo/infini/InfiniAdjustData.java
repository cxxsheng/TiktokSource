package com.ss.android.ugc.aweme.shortvideo.infini;

import android.graphics.Matrix;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class InfiniAdjustData implements Serializable {

    @SerializedName("scale")
    public float scale;

    @SerializedName("selectedIndex")
    public int selectedRatioIndex;

    @SerializedName("translateX")
    public float transX;

    @SerializedName("translateY")
    public float transY;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.scale), Float.valueOf(this.transX), Float.valueOf(this.transY), Integer.valueOf(this.selectedRatioIndex)};
    }

    public final InfiniAdjustData copy(float f, float f2, float f3, int i) {
        return new InfiniAdjustData(f, f2, f3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InfiniAdjustData) {
            return CheckNpe.checkEqual(((InfiniAdjustData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InfiniAdjustData:%s,%s,%s,%s", LIZ());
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

    public InfiniAdjustData() {
        this(1.0f, 0.0f, 0.0f, 0);
    }

    public final Matrix getMatrix() {
        Matrix matrix = new Matrix();
        float f = this.scale;
        matrix.postScale(f, f);
        matrix.postTranslate(this.transX, this.transY);
        return matrix;
    }

    public final boolean hasAdjust() {
        if (this.scale != 1.0f || this.transX != 0.0f || this.transY != 0.0f || this.selectedRatioIndex != 0) {
            return true;
        }
        return false;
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

    public InfiniAdjustData(float f, float f2, float f3, int i) {
        this.scale = f;
        this.transX = f2;
        this.transY = f3;
        this.selectedRatioIndex = i;
    }
}
