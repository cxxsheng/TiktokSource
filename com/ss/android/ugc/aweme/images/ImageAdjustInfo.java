package com.ss.android.ugc.aweme.images;

import android.graphics.Matrix;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class ImageAdjustInfo implements Serializable {

    @SerializedName("isScale")
    public boolean isScale;

    @SerializedName("resultHeight")
    public float resultHeight;

    @SerializedName("resultWidth")
    public float resultWidth;

    @SerializedName("scale")
    public float scale;

    @SerializedName("selectedIndex")
    public int selectedIndex;

    @SerializedName("translateX")
    public float transX;

    @SerializedName("translateY")
    public float transY;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.scale), Float.valueOf(this.transX), Float.valueOf(this.transY), Integer.valueOf(this.selectedIndex), Boolean.valueOf(this.isScale), Float.valueOf(this.resultWidth), Float.valueOf(this.resultHeight)};
    }

    public final ImageAdjustInfo copy(float f, float f2, float f3, int i, boolean z, float f4, float f5) {
        return new ImageAdjustInfo(f, f2, f3, i, z, f4, f5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageAdjustInfo) {
            return CheckNpe.checkEqual(((ImageAdjustInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImageAdjustInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final float getResultHeight() {
        return this.resultHeight;
    }

    public final float getResultWidth() {
        return this.resultWidth;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final float getTransX() {
        return this.transX;
    }

    public final float getTransY() {
        return this.transY;
    }

    public final boolean isScale() {
        return this.isScale;
    }

    public ImageAdjustInfo() {
        this(1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f);
    }

    public final Matrix transToMatrix() {
        Matrix matrix = new Matrix();
        float f = this.scale;
        matrix.postScale(f, f);
        matrix.postTranslate(this.transX, this.transY);
        return matrix;
    }

    public final boolean isInit() {
        if (this.transX == 0.0f && this.transY == 0.0f && this.selectedIndex == 0 && this.resultWidth == 0.0f && this.resultHeight == 0.0f) {
            return true;
        }
        return false;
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

    public final void setSelectedIndex(int i) {
        this.selectedIndex = i;
    }

    public final void setTransX(float f) {
        this.transX = f;
    }

    public final void setTransY(float f) {
        this.transY = f;
    }

    public final void setScale(boolean z) {
        this.isScale = z;
    }

    public final ImageAdjustInfo copyFromMatrix(Matrix matrix, Integer num, Boolean bool, Float f, Float f2) {
        int iIntValue;
        boolean zBooleanValue;
        float fFloatValue;
        float fFloatValue2;
        if (matrix == null) {
            return new ImageAdjustInfo(1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f);
        }
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float f3 = fArr[0];
        float f4 = fArr[2];
        float f5 = fArr[5];
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.selectedIndex;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = this.isScale;
        }
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = this.resultWidth;
        }
        if (f2 != null) {
            fFloatValue2 = f2.floatValue();
        } else {
            fFloatValue2 = this.resultHeight;
        }
        return copy(f3, f4, f5, iIntValue, zBooleanValue, fFloatValue, fFloatValue2);
    }

    public ImageAdjustInfo(float f, float f2, float f3, int i, boolean z, float f4, float f5) {
        this.scale = f;
        this.transX = f2;
        this.transY = f3;
        this.selectedIndex = i;
        this.isScale = z;
        this.resultWidth = f4;
        this.resultHeight = f5;
    }
}
