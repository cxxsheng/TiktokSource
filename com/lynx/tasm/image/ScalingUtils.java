package com.lynx.tasm.image;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.lynx.tasm.utils.PixelUtils;

/* loaded from: classes32.dex */
public class ScalingUtils {

    public interface ScaleType {
        public static final ScaleType FIT_XY = ScaleTypeFitXY.INSTANCE;
        public static final ScaleType FIT_CENTER = ScaleTypeFitCenter.INSTANCE;
        public static final ScaleType CENTER = ScaleTypeCenter.INSTANCE;
        public static final ScaleType CENTER_CROP = ScaleTypeCenterCrop.INSTANCE;

        Matrix getTransform(Matrix matrix, Rect rect, int i, int i2, float f, float f2);
    }

    public static abstract class AbstractScaleType implements ScaleType {
        public abstract void getTransformImpl(Matrix matrix, float f, float f2, float f3, float f4, float f5, float f6);

        @Override // com.lynx.tasm.image.ScalingUtils.ScaleType
        public Matrix getTransform(Matrix matrix, Rect rect, int i, int i2, float f, float f2) {
            getTransformImpl(matrix, rect.width(), rect.height(), i, i2, rect.left, rect.top);
            return matrix;
        }
    }

    public static class ScaleTypeFitXY extends AbstractScaleType {
        public static final ScaleType INSTANCE = new ScaleTypeFitXY();

        public String toString() {
            return "fit_xy";
        }

        @Override // com.lynx.tasm.image.ScalingUtils.AbstractScaleType
        public void getTransformImpl(Matrix matrix, float f, float f2, float f3, float f4, float f5, float f6) {
            matrix.setScale(f / f3, f2 / f4);
            matrix.postTranslate(f5, f6);
        }
    }

    public static class ScaleTypeCenter extends AbstractScaleType {
        public static final ScaleType INSTANCE = new ScaleTypeCenter();

        public String toString() {
            return "center";
        }

        @Override // com.lynx.tasm.image.ScalingUtils.AbstractScaleType
        public void getTransformImpl(Matrix matrix, float f, float f2, float f3, float f4, float f5, float f6) {
            float fDipToPx = PixelUtils.dipToPx(1.0f);
            float fRound = Math.round((f - (f3 * fDipToPx)) * 0.5f);
            float fRound2 = Math.round((f2 - (f4 * fDipToPx)) * 0.5f);
            matrix.setScale(fDipToPx, fDipToPx);
            matrix.postTranslate(fRound, fRound2);
        }
    }

    public static class ScaleTypeCenterCrop extends AbstractScaleType {
        public static final ScaleType INSTANCE = new ScaleTypeCenterCrop();

        public String toString() {
            return "center_crop";
        }

        @Override // com.lynx.tasm.image.ScalingUtils.AbstractScaleType
        public void getTransformImpl(Matrix matrix, float f, float f2, float f3, float f4, float f5, float f6) {
            float f7 = f / f3;
            float f8 = f2 / f4;
            if (f7 > f8) {
                matrix.setScale(f7, f7);
                matrix.postTranslate(f5, ((f2 - (f4 * f7)) / 2.0f) + f6);
            } else {
                matrix.setScale(f8, f8);
                matrix.postTranslate(((f - (f3 * f8)) / 2.0f) + f5, f6);
            }
        }
    }

    public static class ScaleTypeFitCenter extends AbstractScaleType {
        public static final ScaleType INSTANCE = new ScaleTypeFitCenter();

        public String toString() {
            return "fit_center";
        }

        @Override // com.lynx.tasm.image.ScalingUtils.AbstractScaleType
        public void getTransformImpl(Matrix matrix, float f, float f2, float f3, float f4, float f5, float f6) {
            float f7 = f / f3;
            float f8 = f2 / f4;
            if (f7 > f8) {
                matrix.setScale(f8, f8);
                matrix.postTranslate(((f - (f3 * f8)) / 2.0f) + f5, f6);
            } else {
                matrix.setScale(f7, f7);
                matrix.postTranslate(f5, ((f2 - (f4 * f7)) / 2.0f) + f6);
            }
        }
    }
}
