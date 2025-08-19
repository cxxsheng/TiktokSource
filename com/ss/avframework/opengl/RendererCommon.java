package com.ss.avframework.opengl;

import android.graphics.Matrix;
import android.graphics.Point;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.avframework.utils.MatrixUtil;

/* loaded from: classes8.dex */
public class RendererCommon {
    public static float BALANCED_VISIBLE_FRACTION = 0.5625f;
    public static final ThreadLocal<float[]> convertFloatToMatrix = new ThreadLocal<float[]>() { // from class: com.ss.avframework.opengl.RendererCommon.1
        @Override // java.lang.ThreadLocal
        public float[] initialValue() {
            return new float[9];
        }
    };

    public interface GlDrawer {
        void drawOes(int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7);

        void drawRgb(int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7);

        void drawYuv(int[] iArr, float[] fArr, int i, int i2, int i3, int i4, int i5, int i6);

        void release();
    }

    public interface RendererEvents {
        void onFirstFrameRendered();

        void onFrameResolutionChanged(int i, int i2, int i3);
    }

    public enum ScalingType {
        SCALE_ASPECT_FIT,
        SCALE_ASPECT_FILL,
        SCALE_ASPECT_BALANCED
    }

    public static class VideoLayoutMeasure {
        public ScalingType scalingTypeMatchOrientation;
        public ScalingType scalingTypeMismatchOrientation;

        public VideoLayoutMeasure() {
            ScalingType scalingType = ScalingType.SCALE_ASPECT_BALANCED;
            this.scalingTypeMatchOrientation = scalingType;
            this.scalingTypeMismatchOrientation = scalingType;
        }

        public void setScalingType(ScalingType scalingType) {
            this.scalingTypeMatchOrientation = scalingType;
            this.scalingTypeMismatchOrientation = scalingType;
        }

        public void setScalingType(ScalingType scalingType, ScalingType scalingType2) {
            this.scalingTypeMatchOrientation = scalingType;
            this.scalingTypeMismatchOrientation = scalingType2;
        }

        public Point measure(int i, int i2, int i3, int i4) {
            boolean z;
            ScalingType scalingType;
            int defaultSize = View.getDefaultSize(UserPublishActiveness.INVALID_VALUE, i);
            int defaultSize2 = View.getDefaultSize(UserPublishActiveness.INVALID_VALUE, i2);
            if (i3 != 0 && i4 != 0 && defaultSize != 0 && defaultSize2 != 0) {
                float f = i3 / i4;
                float f2 = defaultSize / defaultSize2;
                boolean z2 = true;
                if (f > 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (f2 <= 1.0f) {
                    z2 = false;
                }
                if (z == z2) {
                    scalingType = this.scalingTypeMatchOrientation;
                } else {
                    scalingType = this.scalingTypeMismatchOrientation;
                }
                Point displaySize = RendererCommon.getDisplaySize(scalingType, f, defaultSize, defaultSize2);
                if (View.MeasureSpec.getMode(i) == 1073741824) {
                    displaySize.x = defaultSize;
                }
                if (View.MeasureSpec.getMode(i2) == 1073741824) {
                    displaySize.y = defaultSize2;
                }
                return displaySize;
            }
            return new Point(defaultSize, defaultSize2);
        }
    }

    /* renamed from: com.ss.avframework.opengl.RendererCommon$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$avframework$opengl$RendererCommon$ScalingType;

        static {
            int[] iArr = new int[ScalingType.values().length];
            $SwitchMap$com$ss$avframework$opengl$RendererCommon$ScalingType = iArr;
            try {
                iArr[ScalingType.SCALE_ASPECT_FIT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.av.ope44.RendererCommon$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$avframework$opengl$RendererCommon$ScalingType[ScalingType.SCALE_ASPECT_FILL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.av.ope44.RendererCommon$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$avframework$opengl$RendererCommon$ScalingType[ScalingType.SCALE_ASPECT_BALANCED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.av.ope44.RendererCommon$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static final float[] horizontalFlipMatrix() {
        return new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final float[] identityMatrix() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final float[] verticalFlipMatrix() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};
    }

    public static Matrix convertMatrixToAndroidGraphicsMatrix(float[] fArr) {
        return convertMatrixToAndroidGraphicsMatrix(fArr, false);
    }

    public static float convertScalingTypeToVisibleFraction(ScalingType scalingType) {
        int i = AnonymousClass2.$SwitchMap$com$ss$avframework$opengl$RendererCommon$ScalingType[scalingType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return BALANCED_VISIBLE_FRACTION;
                }
                throw new IllegalArgumentException();
            }
            return 0.0f;
        }
        return 1.0f;
    }

    public static void adjustOrigin(float[] fArr) {
        float f = fArr[12] - ((fArr[0] + fArr[4]) * 0.5f);
        fArr[12] = f;
        float f2 = fArr[13] - ((fArr[1] + fArr[5]) * 0.5f);
        fArr[13] = f2;
        fArr[12] = f + 0.5f;
        fArr[13] = f2 + 0.5f;
    }

    public static float[] convertMatrixFromAndroidGraphicsMatrix(Matrix matrix) {
        if (matrix == null) {
            return null;
        }
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return new float[]{fArr[0], fArr[3], 0.0f, fArr[6], fArr[1], fArr[4], 0.0f, fArr[7], 0.0f, 0.0f, 1.0f, 0.0f, fArr[2], fArr[5], 0.0f, fArr[8]};
    }

    public static Matrix convertMatrixToAndroidGraphicsMatrix(float[] fArr, boolean z) {
        return convertMatrixToAndroidGraphicsMatrix(fArr, z, 0);
    }

    public static float[] multiplyMatrices(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[16];
        android.opengl.Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
        return fArr3;
    }

    public static float[] rotateTextureMatrix(float[] fArr, float f) {
        float[] fArr2 = new float[16];
        android.opengl.Matrix.setRotateM(fArr2, 0, f, 0.0f, 0.0f, 1.0f);
        adjustOrigin(fArr2);
        return multiplyMatrices(fArr, fArr2);
    }

    public static Matrix convertMatrixToAndroidGraphicsMatrix(Matrix matrix, float[] fArr) {
        float[] fArr2;
        if (fArr == null) {
            return null;
        }
        if (MatrixUtil.getEnableMatrixOpt()) {
            ThreadLocal<float[]> threadLocal = convertFloatToMatrix;
            fArr2 = threadLocal.get();
            if (fArr2 == null) {
                fArr2 = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                threadLocal.set(fArr2);
            }
            fArr2[0] = fArr[0];
            fArr2[1] = fArr[4];
            fArr2[2] = fArr[12];
            fArr2[3] = fArr[1];
            fArr2[4] = fArr[5];
            fArr2[5] = fArr[13];
            fArr2[6] = fArr[3];
            fArr2[7] = fArr[7];
            fArr2[8] = fArr[15];
        } else {
            fArr2 = new float[]{fArr[0], fArr[4], fArr[12], fArr[1], fArr[5], fArr[13], fArr[3], fArr[7], fArr[15]};
        }
        matrix.setValues(fArr2);
        return matrix;
    }

    public static Matrix convertMatrixToAndroidGraphicsMatrix(float[] fArr, boolean z, int i) {
        Matrix matrix;
        if (MatrixUtil.getEnableMatrixOpt()) {
            matrix = MatrixUtil.obtainMatrix(i, z);
        } else {
            matrix = new Matrix();
        }
        return convertMatrixToAndroidGraphicsMatrix(matrix, fArr);
    }

    public static float[] getLayoutMatrix(boolean z, float f, float f2) {
        float f3;
        float f4;
        if (f2 > f) {
            f4 = f / f2;
            f3 = 1.0f;
        } else {
            f3 = f2 / f;
            f4 = 1.0f;
        }
        if (z) {
            f3 *= -1.0f;
        }
        float[] fArr = new float[16];
        android.opengl.Matrix.setIdentityM(fArr, 0);
        android.opengl.Matrix.scaleM(fArr, 0, f3, f4, 1.0f);
        adjustOrigin(fArr);
        return fArr;
    }

    public static Point getDisplaySize(ScalingType scalingType, float f, int i, int i2) {
        return getDisplaySize(convertScalingTypeToVisibleFraction(scalingType), f, i, i2);
    }

    public static Point getDisplaySize(float f, float f2, int i, int i2) {
        if (f != 0.0f && f2 != 0.0f) {
            return new Point(Math.min(i, Math.round((i2 / f) * f2)), Math.min(i2, Math.round((i / f) / f2)));
        }
        return new Point(i, i2);
    }

    public static void calcWindRatio(boolean z, boolean z2, boolean z3, int i, int i2, int i3, int i4, float[] fArr) {
        float f;
        float f2;
        float f3;
        float f4 = i3 / i4;
        float f5 = i / i2;
        if (!z ? f4 < f5 : f4 > f5) {
            f2 = f5 / f4;
            f = 1.0f;
        } else {
            f = f4 / f5;
            f2 = 1.0f;
        }
        float f6 = -1.0f;
        if (z2) {
            f3 = -1.0f;
        } else {
            f3 = 1.0f;
        }
        android.opengl.Matrix.scaleM(fArr, 0, f * f3, 1.0f, 1.0f);
        if (!z3) {
            f6 = 1.0f;
        }
        android.opengl.Matrix.scaleM(fArr, 0, 1.0f, f2 * f6, 1.0f);
    }
}
