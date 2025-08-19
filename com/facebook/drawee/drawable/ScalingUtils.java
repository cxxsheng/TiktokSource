package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes32.dex */
public class ScalingUtils {

    public interface ScaleType {
        public static final ScaleType FIT_XY = new AbstractScaleType() { // from class: X.0zIF
            public final String toString() {
                return "fit_xy";
            }

            @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
            public final void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
                float f5 = rect.left;
                float f6 = rect.top;
                matrix.setScale(f3, f4);
                matrix.postTranslate((int) (f5 + 0.5f), (int) (f6 + 0.5f));
            }
        };
        public static final ScaleType FIT_START = new AbstractScaleType() { // from class: X.0zID
            public final String toString() {
                return "fit_start";
            }

            @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
            public final void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
                float fMin = Math.min(f3, f4);
                float f5 = rect.left;
                float f6 = rect.top;
                matrix.setScale(fMin, fMin);
                matrix.postTranslate((int) (f5 + 0.5f), (int) (f6 + 0.5f));
            }
        };
        public static final ScaleType FIT_CENTER = new AbstractScaleType() { // from class: X.0zI7
            public final String toString() {
                return "fit_center";
            }

            @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
            public final void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
                float fMin = Math.min(f3, f4);
                float fWidth = rect.left + ((rect.width() - (i * fMin)) * 0.5f);
                float fHeight = rect.top + ((rect.height() - (i2 * fMin)) * 0.5f);
                matrix.setScale(fMin, fMin);
                matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
            }
        };
        public static final ScaleType FIT_END = new AbstractScaleType() { // from class: X.0zIA
            public final String toString() {
                return "fit_end";
            }

            @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
            public final void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
                float fMin = Math.min(f3, f4);
                float fWidth = rect.left + (rect.width() - (i * fMin));
                float fHeight = rect.top + (rect.height() - (i2 * fMin));
                matrix.setScale(fMin, fMin);
                matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
            }
        };
        public static final ScaleType CENTER = new AbstractScaleType() { // from class: X.0zIE
            public final String toString() {
                return "center";
            }

            @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
            public final void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
                matrix.setTranslate((int) (rect.left + ((rect.width() - i) * 0.5f) + 0.5f), (int) (rect.top + ((rect.height() - i2) * 0.5f) + 0.5f));
            }
        };
        public static final ScaleType CENTER_INSIDE = new AbstractScaleType() { // from class: X.0zI9
            public final String toString() {
                return "center_inside";
            }

            @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
            public final void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
                float fMin = Math.min(Math.min(f3, f4), 1.0f);
                float fWidth = rect.left + ((rect.width() - (i * fMin)) * 0.5f);
                float fHeight = rect.top + ((rect.height() - (i2 * fMin)) * 0.5f);
                matrix.setScale(fMin, fMin);
                matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
            }
        };
        public static final ScaleType CENTER_CROP = new AbstractScaleType() { // from class: X.0zIC
            public final String toString() {
                return "center_crop";
            }

            @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
            public final void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
                float fWidth;
                float fHeight;
                if (f4 > f3) {
                    fWidth = rect.left + ((rect.width() - (i * f4)) * 0.5f);
                    fHeight = rect.top;
                    f3 = f4;
                } else {
                    fWidth = rect.left;
                    fHeight = ((rect.height() - (i2 * f3)) * 0.5f) + rect.top;
                }
                matrix.setScale(f3, f3);
                matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
            }
        };
        public static final ScaleType FOCUS_CROP = new AbstractScaleType() { // from class: X.0zI8
            public final String toString() {
                return "focus_crop";
            }

            @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
            public final void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
                float fMax;
                float fMax2;
                if (f4 > f3) {
                    float f5 = i * f4;
                    fMax = rect.left + Math.max(Math.min((rect.width() * 0.5f) - (f * f5), 0.0f), rect.width() - f5);
                    fMax2 = rect.top;
                    f3 = f4;
                } else {
                    fMax = rect.left;
                    float f6 = i2 * f3;
                    fMax2 = Math.max(Math.min((rect.height() * 0.5f) - (f2 * f6), 0.0f), rect.height() - f6) + rect.top;
                }
                matrix.setScale(f3, f3);
                matrix.postTranslate((int) (fMax + 0.5f), (int) (fMax2 + 0.5f));
            }
        };
        public static final ScaleType FIT_BOTTOM_START = new AbstractScaleType() { // from class: X.0zIB
            public final String toString() {
                return "fit_bottom_start";
            }

            @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
            public final void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
                float fMin = Math.min(f3, f4);
                float f5 = rect.left;
                float fHeight = rect.top + (rect.height() - (i2 * fMin));
                matrix.setScale(fMin, fMin);
                matrix.postTranslate((int) (f5 + 0.5f), (int) (fHeight + 0.5f));
            }
        };

        Matrix getTransform(Matrix matrix, Rect rect, int i, int i2, float f, float f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ScaleTypeDrawable getActiveScaleTypeDrawable(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof ScaleTypeDrawable) {
            return (ScaleTypeDrawable) drawable;
        }
        if (drawable instanceof DrawableParent) {
            return getActiveScaleTypeDrawable(((DrawableParent) drawable).getDrawable());
        }
        if (drawable instanceof ArrayDrawable) {
            ArrayDrawable arrayDrawable = (ArrayDrawable) drawable;
            int numberOfLayers = arrayDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                ScaleTypeDrawable activeScaleTypeDrawable = getActiveScaleTypeDrawable(arrayDrawable.getDrawable(i));
                if (activeScaleTypeDrawable != null) {
                    return activeScaleTypeDrawable;
                }
            }
        }
        return null;
    }

    public static abstract class AbstractScaleType implements ScaleType {
        public abstract void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4);

        @Override // com.facebook.drawee.drawable.ScalingUtils.ScaleType
        public Matrix getTransform(Matrix matrix, Rect rect, int i, int i2, float f, float f2) {
            getTransformImpl(matrix, rect, i, i2, f, f2, rect.width() / i, rect.height() / i2);
            return matrix;
        }
    }
}
