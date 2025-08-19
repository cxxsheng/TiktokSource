package com.lynx.tasm.behavior.ui.utils;

import android.renderscript.Matrix4f;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.FloatUtils;
import com.lynx.tasm.utils.MatrixMathUtils;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes46.dex */
public class TransformProps {
    public float mTransformOriginX;
    public float mTransformOriginY;
    public LinkedHashMap<String, Float> mTransformPropsMap = new LinkedHashMap<>();

    public float getTransformOriginX() {
        return this.mTransformOriginX;
    }

    public float getTransformOriginY() {
        return this.mTransformOriginY;
    }

    public void reset() {
        this.mTransformPropsMap.clear();
    }

    public TransformProps() {
        reset();
    }

    public float getRotation() {
        Float f = this.mTransformPropsMap.get("rotate");
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public float getRotationX() {
        Float f = this.mTransformPropsMap.get("rotateX");
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public float getRotationY() {
        Float f = this.mTransformPropsMap.get("rotateY");
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public float getScaleX() {
        Float f = this.mTransformPropsMap.get("scaleX");
        if (f != null) {
            return f.floatValue();
        }
        return 1.0f;
    }

    public float getScaleY() {
        Float f = this.mTransformPropsMap.get("scaleY");
        if (f != null) {
            return f.floatValue();
        }
        return 1.0f;
    }

    public float getSkewX() {
        Float f = this.mTransformPropsMap.get("skewX");
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public float getSkewY() {
        Float f = this.mTransformPropsMap.get("skewY");
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public float getTranslationX() {
        Float f = this.mTransformPropsMap.get("translateX");
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public float getTranslationY() {
        Float f = this.mTransformPropsMap.get("translateY");
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public float getTranslationZ() {
        Float f = this.mTransformPropsMap.get("translateZ");
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public Matrix4f transformPropsToMatrix4f() {
        Matrix4f matrix4f = new Matrix4f();
        matrix4f.translate(getTranslationX(), getTranslationY(), getTranslationZ());
        matrix4f.rotate(getRotationX(), 1.0f, 0.0f, 0.0f);
        matrix4f.rotate(getRotationY(), 0.0f, 1.0f, 0.0f);
        matrix4f.rotate(getRotation(), 0.0f, 0.0f, 1.0f);
        matrix4f.scale(getScaleX(), getScaleY(), 1.0f);
        float skewX = getSkewX();
        float skewY = getSkewY();
        Matrix4f matrix4f2 = new Matrix4f();
        matrix4f2.set(0, 1, skewX);
        Matrix4f matrix4f3 = new Matrix4f();
        matrix4f3.set(1, 0, skewY);
        matrix4f.multiply(matrix4f2);
        matrix4f.multiply(matrix4f3);
        return matrix4f;
    }

    public void setTransformOriginX(float f) {
        this.mTransformOriginX = f;
    }

    public void setTransformOriginY(float f) {
        this.mTransformOriginY = f;
    }

    public void setRotation(float f) {
        this.mTransformPropsMap.put("rotate", Float.valueOf(f));
    }

    public void setRotationX(float f) {
        this.mTransformPropsMap.put("rotateX", Float.valueOf(f));
    }

    public void setRotationY(float f) {
        this.mTransformPropsMap.put("rotateY", Float.valueOf(f));
    }

    public void setScaleX(float f) {
        this.mTransformPropsMap.put("scaleX", Float.valueOf(f));
    }

    public void setScaleY(float f) {
        this.mTransformPropsMap.put("scaleY", Float.valueOf(f));
    }

    public void setTranslationX(float f) {
        this.mTransformPropsMap.put("translateX", Float.valueOf(f));
    }

    public void setTranslationY(float f) {
        this.mTransformPropsMap.put("translateY", Float.valueOf(f));
    }

    public void setTranslationZ(float f) {
        this.mTransformPropsMap.put("translateZ", Float.valueOf(f));
    }

    public static double[] convertFloatsToDoubles(float[] fArr) {
        if (fArr == null) {
            return null;
        }
        double[] dArr = new double[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            dArr[i] = fArr[i];
        }
        return dArr;
    }

    public void setSkewX(float f) {
        this.mTransformPropsMap.put("skewX", Float.valueOf((float) Math.tan(f)));
    }

    public void setSkewY(float f) {
        this.mTransformPropsMap.put("skewY", Float.valueOf((float) Math.tan(f)));
    }

    private void setMatrixDecompositionContext(MatrixMathUtils.MatrixDecompositionContext matrixDecompositionContext) {
        setTranslationX(FloatUtils.sanitizeFloatPropertyValue(matrixDecompositionContext.getTranslationX()));
        setTranslationY(FloatUtils.sanitizeFloatPropertyValue(matrixDecompositionContext.getTranslationY()));
        setTranslationZ(FloatUtils.sanitizeFloatPropertyValue(matrixDecompositionContext.getTranslationZ()));
        setRotation(FloatUtils.sanitizeFloatPropertyValue(matrixDecompositionContext.getRotation()));
        setRotationX(FloatUtils.sanitizeFloatPropertyValue(matrixDecompositionContext.getRotationX()));
        setRotationY(FloatUtils.sanitizeFloatPropertyValue(matrixDecompositionContext.getRotationY()));
        setScaleX(FloatUtils.sanitizeFloatPropertyValue(matrixDecompositionContext.getScaleX()));
        setScaleY(FloatUtils.sanitizeFloatPropertyValue(matrixDecompositionContext.getScaleY()));
    }

    public static void matrix4fToTransformProps(Matrix4f matrix4f, TransformProps transformProps) {
        MatrixMathUtils.MatrixDecompositionContext matrixDecompositionContext = new MatrixMathUtils.MatrixDecompositionContext();
        matrixDecompositionContext.reset();
        MatrixMathUtils.decomposeMatrix(convertFloatsToDoubles(matrix4f.getArray()), matrixDecompositionContext);
        transformProps.setMatrixDecompositionContext(matrixDecompositionContext);
    }

    public float toFinalValue(TransformRaw transformRaw, float f) {
        if (transformRaw.isP0Percent()) {
            return transformRaw.getP0() * f;
        }
        return transformRaw.getP0();
    }

    public static TransformProps processTransformOrigin(TransformOrigin transformOrigin, float f, float f2) {
        TransformProps transformProps = new TransformProps();
        transformProps.setTransformOriginX(f * 0.5f);
        transformProps.setTransformOriginY(0.5f * f2);
        if (transformOrigin != null && transformOrigin != TransformOrigin.TRANSFORM_ORIGIN_DEFAULT) {
            if (transformOrigin.isP0Valid()) {
                float p0 = transformOrigin.getP0();
                if (transformOrigin.isP0Percent()) {
                    p0 *= f;
                }
                transformProps.setTransformOriginX(p0);
            }
            if (transformOrigin.isP1Valid()) {
                float p1 = transformOrigin.getP1();
                if (transformOrigin.isP1Percent()) {
                    p1 *= f2;
                }
                transformProps.setTransformOriginY(p1);
            }
        }
        return transformProps;
    }

    public float GetRawLengthValue(TransformRaw transformRaw, int i, float f) {
        int iRound;
        if (i == 0) {
            float value = transformRaw.getPlatformLengthP0().getValue(f);
            if (transformRaw.isP0Percent()) {
                iRound = Math.round(value);
            } else {
                return value;
            }
        } else if (i == 1) {
            float value2 = transformRaw.getPlatformLengthP1().getValue(f);
            if (!transformRaw.isP1Percent()) {
                return value2;
            }
            iRound = Math.round(value2);
        } else if (i == 2) {
            float value3 = transformRaw.getPlatformLengthP2().getValue(f);
            if (!transformRaw.isP2Percent()) {
                return value3;
            }
            iRound = Math.round(value3);
        } else {
            return 0.0f;
        }
        return iRound;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x000a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Matrix getTransformMatrix(float r6, float r7, android.graphics.Matrix r8) {
        /*
            r5 = this;
            java.util.LinkedHashMap<java.lang.String, java.lang.Float> r0 = r5.mTransformPropsMap
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r4 = r0.iterator()
        La:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.Float r0 = (java.lang.Float) r0
            float r3 = r0.floatValue()
            r1.getClass()
            int r0 = r1.hashCode()
            switch(r0) {
                case -1721943862: goto L58;
                case -1721943861: goto L4e;
                case -925180581: goto L45;
                case -908189618: goto L3b;
                case -908189617: goto L31;
                default: goto L30;
            }
        L30:
            goto La
        L31:
            java.lang.String r0 = "scaleY"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La
            r2 = 4
            goto L61
        L3b:
            java.lang.String r0 = "scaleX"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La
            r2 = 3
            goto L61
        L45:
            java.lang.String r0 = "rotate"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L70
            goto La
        L4e:
            java.lang.String r0 = "translateY"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La
            r2 = 1
            goto L61
        L58:
            java.lang.String r0 = "translateX"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La
            r2 = 0
        L61:
            r1 = 1065353216(0x3f800000, float:1.0)
            r0 = 0
            switch(r2) {
                case 0: goto L78;
                case 1: goto L74;
                case 2: goto L70;
                case 3: goto L6c;
                case 4: goto L68;
                default: goto L67;
            }
        L67:
            goto La
        L68:
            r8.preScale(r1, r3, r6, r7)
            goto La
        L6c:
            r8.preScale(r3, r1, r6, r7)
            goto La
        L70:
            r8.preRotate(r3, r6, r7)
            goto La
        L74:
            r8.preTranslate(r0, r3)
            goto La
        L78:
            r8.preTranslate(r3, r0)
            goto La
        L7c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.utils.TransformProps.getTransformMatrix(float, float, android.graphics.Matrix):android.graphics.Matrix");
    }

    public static TransformProps processTransform(List<TransformRaw> list, float f, float f2, int i, int i2, int i3, int i4) {
        TransformProps transformProps = new TransformProps();
        if (list != null && !list.isEmpty()) {
            for (TransformRaw transformRaw : list) {
                int transformType = transformRaw.getTransformType();
                if (transformType != 1) {
                    if (transformType != 2) {
                        switch (transformType) {
                            case 4:
                                transformProps.setTranslationY(transformProps.GetRawLengthValue(transformRaw, 0, i4));
                                continue;
                            case 8:
                                transformProps.setTranslationZ(transformProps.GetRawLengthValue(transformRaw, 0, 0.0f));
                                continue;
                            case 16:
                                break;
                            case 32:
                            case 256:
                                transformProps.setRotation(transformRaw.getP0());
                                continue;
                            case 64:
                                transformProps.setRotationX(transformRaw.getP0());
                                continue;
                            case 128:
                                transformProps.setRotationY(transformRaw.getP0());
                                continue;
                            case 512:
                                transformProps.setScaleX(transformRaw.getP0());
                                transformProps.setScaleY(transformRaw.getP1());
                                continue;
                            case 1024:
                                transformProps.setScaleX(transformRaw.getP0());
                                continue;
                            case 2048:
                                transformProps.setScaleY(transformRaw.getP0());
                                continue;
                            case 4096:
                                transformProps.setSkewX((float) MatrixMathUtils.degreesToRadians(transformRaw.getP0()));
                                transformProps.setSkewY((float) MatrixMathUtils.degreesToRadians(transformRaw.getP1()));
                                continue;
                            case 8192:
                                transformProps.setSkewX((float) MatrixMathUtils.degreesToRadians(transformRaw.getP0()));
                                continue;
                            case 16384:
                                transformProps.setSkewY((float) MatrixMathUtils.degreesToRadians(transformRaw.getP0()));
                                continue;
                            case 32768:
                            case LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP /* 65536 */:
                                Matrix4f matrix4f = new Matrix4f(transformRaw.getTransformRawData());
                                MatrixMathUtils.MatrixDecompositionContext matrixDecompositionContext = new MatrixMathUtils.MatrixDecompositionContext();
                                matrixDecompositionContext.reset();
                                MatrixMathUtils.decomposeMatrix(convertFloatsToDoubles(matrix4f.getArray()), matrixDecompositionContext);
                                transformProps.setMatrixDecompositionContext(matrixDecompositionContext);
                                continue;
                            default:
                                LLog.DTHROW();
                                return null;
                        }
                    } else {
                        transformProps.setTranslationX(transformProps.GetRawLengthValue(transformRaw, 0, i3));
                    }
                }
                transformProps.setTranslationX(transformProps.GetRawLengthValue(transformRaw, 0, i3));
                transformProps.setTranslationY(transformProps.GetRawLengthValue(transformRaw, 1, i4));
                transformProps.setTranslationZ(transformProps.GetRawLengthValue(transformRaw, 2, 0.0f));
            }
        }
        return transformProps;
    }

    public static TransformProps processTransformInOrder(List<TransformRaw> list, float f, float f2, int i, int i2, int i3, int i4) {
        TransformProps transformProps = new TransformProps();
        if (list != null && !list.isEmpty()) {
            Matrix4f matrix4f = new Matrix4f();
            for (TransformRaw transformRaw : list) {
                int transformType = transformRaw.getTransformType();
                if (transformType != 1) {
                    if (transformType != 2) {
                        switch (transformType) {
                            case 4:
                                matrix4f.translate(0.0f, transformProps.GetRawLengthValue(transformRaw, 0, i4), 0.0f);
                                continue;
                            case 8:
                                matrix4f.translate(0.0f, 0.0f, transformProps.GetRawLengthValue(transformRaw, 0, 0.0f));
                                continue;
                            case 16:
                                break;
                            case 32:
                            case 256:
                                matrix4f.rotate(transformRaw.getP0(), 0.0f, 0.0f, 1.0f);
                                continue;
                            case 64:
                                matrix4f.rotate(transformRaw.getP0(), 1.0f, 0.0f, 0.0f);
                                continue;
                            case 128:
                                matrix4f.rotate(transformRaw.getP0(), 0.0f, 1.0f, 0.0f);
                                continue;
                            case 512:
                                matrix4f.scale(transformRaw.getP0(), transformRaw.getP1(), 1.0f);
                                continue;
                            case 1024:
                                matrix4f.scale(transformRaw.getP0(), 1.0f, 1.0f);
                                continue;
                            case 2048:
                                matrix4f.scale(1.0f, transformRaw.getP0(), 1.0f);
                                continue;
                            case 4096:
                                transformProps.setSkewX((float) MatrixMathUtils.degreesToRadians(transformRaw.getP0()));
                                transformProps.setSkewY((float) MatrixMathUtils.degreesToRadians(transformRaw.getP1()));
                                continue;
                            case 8192:
                                transformProps.setSkewX((float) MatrixMathUtils.degreesToRadians(transformRaw.getP0()));
                                continue;
                            case 16384:
                                transformProps.setSkewY((float) MatrixMathUtils.degreesToRadians(transformRaw.getP0()));
                                continue;
                            case 32768:
                            case LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP /* 65536 */:
                                matrix4f.multiply(new Matrix4f(transformRaw.getTransformRawData()));
                                continue;
                            default:
                                LLog.DTHROW();
                                return null;
                        }
                    } else {
                        matrix4f.translate(transformProps.GetRawLengthValue(transformRaw, 0, i3), 0.0f, 0.0f);
                    }
                }
                matrix4f.translate(transformProps.GetRawLengthValue(transformRaw, 0, i3), transformProps.GetRawLengthValue(transformRaw, 1, i4), transformProps.GetRawLengthValue(transformRaw, 2, 0.0f));
            }
            MatrixMathUtils.MatrixDecompositionContext matrixDecompositionContext = new MatrixMathUtils.MatrixDecompositionContext();
            matrixDecompositionContext.reset();
            MatrixMathUtils.decomposeMatrix(convertFloatsToDoubles(matrix4f.getArray()), matrixDecompositionContext);
            transformProps.setMatrixDecompositionContext(matrixDecompositionContext);
        }
        return transformProps;
    }
}
