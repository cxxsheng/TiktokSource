package com.facebook.keyframes.model;

import X.C1ERF;
import X.C1ERJ;
import X.C1ERM;
import X.C1ERN;
import X.C1ERV;
import X.C1ERX;
import Y.AComparatorS98S0000000_49;
import android.graphics.Matrix;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.keyframes.model.KFAnimation;
import java.util.List;

/* loaded from: classes46.dex */
public final class KFAnimation {
    public static final AComparatorS98S0000000_49 LIZLLL = new AComparatorS98S0000000_49(9);
    public final PropertyType LIZ;
    public final List<C1ERV> LIZIZ;
    public final C1ERN LIZJ;

    public enum PropertyType {
        SCALE(true),
        ROTATION(true),
        POSITION(true),
        X_POSITION(true),
        Y_POSITION(true),
        ANCHOR_POINT(false),
        STROKE_WIDTH(false);

        public final boolean mIsMatrixBased;

        public boolean isMatrixBased() {
            return this.mIsMatrixBased;
        }

        PropertyType(boolean z) {
            this.mIsMatrixBased = z;
        }
    }

    public KFAnimation(final PropertyType propertyType, List list, final float[] fArr, final float[][][] fArr2) {
        boolean z;
        boolean z2;
        boolean z3;
        if (propertyType != null) {
            z = true;
        } else {
            z = false;
        }
        C1ERJ.LIZ(propertyType, "property", z);
        this.LIZ = propertyType;
        final List<C1ERV> listLIZ = C1ERX.LIZ(list);
        if (list != null && list.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1ERJ.LIZ(listLIZ, "key_values", z2);
        this.LIZIZ = listLIZ;
        C1ERJ.LIZ(fArr2, "timing_curves", C1ERJ.LIZIZ(fArr2, listLIZ.size()));
        if (fArr != null && fArr.length != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        C1ERJ.LIZ(fArr, "anchor", z3);
        if (propertyType.isMatrixBased()) {
            if (propertyType.isMatrixBased()) {
                this.LIZJ = new C1ERN<C1ERV, Matrix>(propertyType, listLIZ, fArr, fArr2) { // from class: X.1ERO
                    public final KFAnimation.PropertyType LJ;
                    public final float[] LJFF;

                    {
                        super(listLIZ, fArr2);
                        this.LJ = propertyType;
                        fArr = fArr == null ? new float[2] : fArr;
                        this.LJFF = fArr;
                        if (propertyType == KFAnimation.PropertyType.POSITION) {
                            fArr[0] = ((C1ERV) listLIZ.get(0)).LIZIZ[0];
                            fArr[1] = ((C1ERV) listLIZ.get(0)).LIZIZ[1];
                        }
                    }

                    @Override // X.C1ERN
                    public final void LIZIZ(InterfaceC2285471ERa interfaceC2285471ERa, InterfaceC2285471ERa interfaceC2285471ERa2, float f, Matrix matrix) {
                        float f2;
                        float f3;
                        float f4;
                        float f5;
                        C1ERV c1erv = (C1ERV) interfaceC2285471ERa;
                        C1ERV c1erv2 = (C1ERV) interfaceC2285471ERa2;
                        Matrix matrix2 = matrix;
                        int i = C1ERU.LIZ[this.LJ.ordinal()];
                        float f6 = 0.0f;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i == 5) {
                                            if (c1erv2 == null) {
                                                matrix2.postTranslate(0.0f, c1erv.LIZIZ[0]);
                                                return;
                                            } else {
                                                float f7 = c1erv.LIZIZ[0];
                                                matrix2.postTranslate(0.0f, f7 + ((c1erv2.LIZIZ[0] - f7) * f));
                                                return;
                                            }
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Cannot apply matrix transformation to ");
                                        sb.append(this.LJ);
                                        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                                    }
                                    if (c1erv2 == null) {
                                        matrix2.postTranslate(c1erv.LIZIZ[0], 0.0f);
                                        return;
                                    } else {
                                        float f8 = c1erv.LIZIZ[0];
                                        matrix2.postTranslate(f8 + ((c1erv2.LIZIZ[0] - f8) * f), 0.0f);
                                        return;
                                    }
                                }
                                if (c1erv2 == null) {
                                    return;
                                }
                                float[] fArr3 = c1erv.LIZIZ;
                                float f9 = fArr3[0];
                                float[] fArr4 = c1erv2.LIZIZ;
                                float f10 = fArr4[0];
                                float f11 = fArr3[1];
                                float f12 = fArr4[1];
                                float[] fArr5 = this.LJFF;
                                matrix2.postTranslate((f9 + ((f10 - f9) * f)) - fArr5[0], (f11 + ((f12 - f11) * f)) - fArr5[1]);
                                return;
                            }
                            if (c1erv2 == null) {
                                float[] fArr6 = c1erv.LIZIZ;
                                float f13 = fArr6[0] / 100.0f;
                                float f14 = fArr6[1] / 100.0f;
                                float[] fArr7 = this.LJFF;
                                if (fArr7 != null) {
                                    f5 = fArr7[0];
                                    f6 = fArr7[1];
                                } else {
                                    f5 = 0.0f;
                                }
                                matrix2.postScale(f13, f14, f5, f6);
                                return;
                            }
                            float[] fArr8 = c1erv.LIZIZ;
                            float f15 = fArr8[0];
                            float[] fArr9 = c1erv2.LIZIZ;
                            float f16 = fArr9[0];
                            float f17 = fArr8[1];
                            float f18 = (f15 + ((f16 - f15) * f)) / 100.0f;
                            float f19 = (f17 + ((fArr9[1] - f17) * f)) / 100.0f;
                            float[] fArr10 = this.LJFF;
                            if (fArr10 != null) {
                                f4 = fArr10[0];
                                f6 = fArr10[1];
                            } else {
                                f4 = 0.0f;
                            }
                            matrix2.postScale(f18, f19, f4, f6);
                            return;
                        }
                        if (c1erv2 == null) {
                            float f20 = c1erv.LIZIZ[0];
                            float[] fArr11 = this.LJFF;
                            if (fArr11 != null) {
                                f3 = fArr11[0];
                                f6 = fArr11[1];
                            } else {
                                f3 = 0.0f;
                            }
                            matrix2.postRotate(f20, f3, f6);
                            return;
                        }
                        float f21 = c1erv.LIZIZ[0];
                        float f22 = f21 + ((c1erv2.LIZIZ[0] - f21) * f);
                        float[] fArr12 = this.LJFF;
                        if (fArr12 != null) {
                            f2 = fArr12[0];
                            f6 = fArr12[1];
                        } else {
                            f2 = 0.0f;
                        }
                        matrix2.postRotate(f22, f2, f6);
                    }
                };
                return;
            }
            throw new IllegalArgumentException("Cannot create a KeyFramedMatrixAnimation from a non matrix based KFAnimation.");
        }
        PropertyType propertyType2 = PropertyType.STROKE_WIDTH;
        if (propertyType == propertyType2) {
            if (propertyType == propertyType2) {
                this.LIZJ = new C1ERN<C1ERV, C1ERF>(listLIZ, fArr2) { // from class: X.1ERL
                    @Override // X.C1ERN
                    public final void LIZIZ(InterfaceC2285471ERa interfaceC2285471ERa, InterfaceC2285471ERa interfaceC2285471ERa2, float f, C1ERF c1erf) {
                        C1ERV c1erv = (C1ERV) interfaceC2285471ERa;
                        C1ERV c1erv2 = (C1ERV) interfaceC2285471ERa2;
                        C1ERF c1erf2 = c1erf;
                        if (c1erv2 == null) {
                            c1erf2.LIZ = c1erv.LIZIZ[0];
                        } else {
                            float f2 = c1erv.LIZIZ[0];
                            c1erf2.LIZ = f2 + ((c1erv2.LIZIZ[0] - f2) * f);
                        }
                    }
                };
                return;
            }
            throw new IllegalArgumentException("Cannot create a KeyFramedStrokeWidth object from a non STROKE_WIDTH animation.");
        }
        if (propertyType == PropertyType.ANCHOR_POINT) {
            float[] fArr3 = listLIZ.get(0).LIZIZ;
            this.LIZJ = new C1ERM(fArr3[0], fArr3[1]);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown property type for animation post processing: ");
            sb.append(propertyType);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
