package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ETO;
import X.C0ETQ;
import X.C0EU7;
import X.C0EU8;
import X.C0EU9;
import X.C0EUE;
import X.C0EUG;
import X.C0EUO;
import X.C0EUZ;
import X.C0EV2;
import X.C0EYK;
import X.C0EYM;
import X.C0F8Q;
import X.C0F8Z;
import X.C0FJY;
import X.C369340ETh;
import X.C369490ETw;
import X.C370240EWt;
import X.InterfaceC369390ETm;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PolystarShape implements Shape, InterfaceC369390ETm {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final AnimatedVector2 LIZLLL;
    public final int LJ;
    public final AnimatedNumber LJFF;
    public final AnimatedNumber LJI;
    public final AnimatedNumber LJII;
    public final AnimatedNumber LJIIIIZZ;
    public final AnimatedNumber LJIIIZ;
    public final AnimatedNumber LJIIJ;
    public final byte LJIIJJI;
    public final C0FJY LJIIL;
    public final C0FJY LJIILIIL;
    public final C0EYK LJIILJJIL;
    public C0ETO LJIILL;

    public static final class Companion {
        public final KSerializer<PolystarShape> serializer() {
            return PolystarShape$$serializer.LIZ;
        }
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final Shape LIZIZ() {
        return new PolystarShape(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL.LJIIIIZZ(), this.LJ, this.LJFF.LJIIIIZZ(), this.LJI.LJIIIIZZ(), this.LJII.LJIIIIZZ(), this.LJIIIIZZ.LJIIIIZZ(), this.LJIIIZ.LJIIIIZZ(), this.LJIIJ.LJIIIIZZ(), this.LJIIJJI);
    }

    @Override // X.InterfaceC369390ETm
    public final C0F8Q LIZJ(C0EV2 state) {
        boolean z;
        float f;
        float fCos;
        float fSin;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJIIL.reset();
        if (((Boolean) C370240EWt.LIZ(null, state, Boolean.valueOf(this.LIZJ))).booleanValue()) {
            return this.LJIIL;
        }
        byte b = this.LJIIJJI;
        StarType.Companion.getClass();
        if (b == StarType.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        float f9 = 0.0f;
        if (z) {
            float fFloatValue = this.LJIIJ.LIZIZ(state).floatValue();
            float fFloatValue2 = (this.LJIIIZ.LIZIZ(state).floatValue() - 90.0f) * C369340ETh.LIZ;
            double d = fFloatValue;
            float f10 = (float) (6.283185307179586d / d);
            if (this.LJ == 3) {
                f10 *= -1.0f;
            }
            float f11 = f10 / 2.0f;
            float f12 = fFloatValue - ((int) fFloatValue);
            if (f12 != 0.0f) {
                fFloatValue2 += (1.0f - f12) * f11;
            }
            float fFloatValue3 = this.LJII.LIZIZ(state).floatValue();
            float fFloatValue4 = this.LJI.LIZIZ(state).floatValue();
            float fLJI = C0EU7.LJI(this.LJFF, state);
            float fLJI2 = C0EU7.LJI(this.LJIIIIZZ, state);
            if (f12 == 0.0f) {
                double d2 = fFloatValue2;
                fCos = ((float) Math.cos(d2)) * fFloatValue3;
                fSin = ((float) Math.sin(d2)) * fFloatValue3;
                this.LJIIL.LIZIZ(fCos, fSin);
                f2 = fFloatValue2 + f11;
                f = 0.0f;
            } else {
                f = ((fFloatValue3 - fFloatValue4) * f12) + fFloatValue4;
                double d3 = fFloatValue2;
                fCos = ((float) Math.cos(d3)) * f;
                fSin = ((float) Math.sin(d3)) * f;
                this.LJIIL.LIZIZ(fCos, fSin);
                f2 = fFloatValue2 + ((f10 * f12) / 2.0f);
            }
            int iCeil = (int) (((float) Math.ceil(d)) * 2);
            float f13 = fSin;
            float f14 = fCos;
            int i = 0;
            boolean z2 = false;
            while (i < iCeil) {
                if (z2) {
                    f3 = fFloatValue3;
                } else {
                    f3 = fFloatValue4;
                }
                if (f != f9 && i == iCeil - 2) {
                    f4 = (f10 * f12) / 2.0f;
                } else {
                    f4 = f11;
                }
                if (f != f9 && i == iCeil - 1) {
                    f3 = f;
                }
                double d4 = f2;
                float fCos2 = ((float) Math.cos(d4)) * f3;
                float fSin2 = ((float) Math.sin(d4)) * f3;
                if (fLJI == 0.0f && fLJI2 == 0.0f) {
                    if (i == iCeil - 1) {
                        this.LJIIL.LJIILJJIL(fCos, fSin);
                    } else {
                        this.LJIIL.LJIILJJIL(fCos2, fSin2);
                    }
                } else {
                    double dAtan2 = ((float) Math.atan2(f13, f14)) - 1.5707963267948966d;
                    float fCos3 = (float) Math.cos(dAtan2);
                    float fSin3 = (float) Math.sin(dAtan2);
                    double dAtan22 = ((float) Math.atan2(fSin2, fCos2)) - 1.5707963267948966d;
                    float fCos4 = (float) Math.cos(dAtan22);
                    float fSin4 = (float) Math.sin(dAtan22);
                    if (z2) {
                        f5 = fLJI;
                        f6 = fLJI2;
                        f7 = fFloatValue4;
                        f8 = fFloatValue3;
                    } else {
                        f5 = fLJI2;
                        f6 = fLJI;
                        f7 = fFloatValue3;
                        f8 = fFloatValue4;
                    }
                    float f15 = f7 * f5 * 0.47829f;
                    float f16 = fCos3 * f15;
                    float f17 = f15 * fSin3;
                    float f18 = f8 * f6 * 0.47829f;
                    float f19 = fCos4 * f18;
                    float f20 = f18 * fSin4;
                    if (f12 != 0.0f) {
                        if (i == 0) {
                            f16 *= f12;
                            f17 *= f12;
                        } else if (i == iCeil - 1) {
                            f19 *= f12;
                            f20 *= f12;
                        }
                    }
                    this.LJIIL.LJIIL(f14 - f16, f13 - f17, fCos2 + f19, fSin2 + f20, fCos2, fSin2);
                }
                f2 += f4;
                z2 = !z2;
                i++;
                f9 = 0.0f;
                f14 = fCos2;
                f13 = fSin2;
            }
            C0EYM c0eymLIZIZ = this.LIZLLL.LIZIZ(state);
            if (!(!C0EYM.LIZIZ(c0eymLIZIZ.LIZ, C0EYM.LIZIZ))) {
                c0eymLIZIZ = null;
            }
            C0EYM c0eym = c0eymLIZIZ;
            if (c0eym != null) {
                this.LJIIL.LJIJI(c0eym.LIZ);
            }
            this.LJIIL.close();
        } else if (b == StarType.LIZJ) {
            int iFloor = (int) Math.floor(this.LJIIJ.LIZIZ(state).floatValue());
            float fFloatValue5 = (this.LJIIIZ.LIZIZ(state).floatValue() - 90.0f) * C369340ETh.LIZ;
            float f21 = (float) (6.283185307179586d / iFloor);
            float fLJI3 = C0EU7.LJI(this.LJIIIIZZ, state);
            float fFloatValue6 = this.LJII.LIZIZ(state).floatValue();
            double d5 = fFloatValue5;
            float fCos5 = ((float) Math.cos(d5)) * fFloatValue6;
            float fSin5 = ((float) Math.sin(d5)) * fFloatValue6;
            this.LJIIL.LIZIZ(fCos5, fSin5);
            float f22 = fFloatValue5 + f21;
            int i2 = 0;
            while (i2 < iFloor) {
                double d6 = f22;
                float fCos6 = ((float) Math.cos(d6)) * fFloatValue6;
                float fSin6 = ((float) Math.sin(d6)) * fFloatValue6;
                if (fLJI3 == 0.0f) {
                    if (i2 != iFloor - 1) {
                        this.LJIIL.LJIILJJIL(fCos6, fSin6);
                    }
                } else {
                    double dAtan23 = ((float) Math.atan2(r6, r4)) - 1.5707963267948966d;
                    double dCos = Math.cos(dAtan23);
                    double dSin = Math.sin(dAtan23);
                    double dAtan24 = ((float) Math.atan2(fSin6, fCos6)) - 1.5707963267948966d;
                    float fCos7 = (float) Math.cos(dAtan24);
                    float fSin7 = (float) Math.sin(dAtan24);
                    float f23 = fFloatValue6 * fLJI3 * 0.25f;
                    double d7 = f23;
                    float f24 = fCos7 * f23;
                    float f25 = f23 * fSin7;
                    float f26 = (float) (fCos5 - (dCos * d7));
                    float f27 = (float) (fSin5 - (d7 * dSin));
                    float f28 = fCos6 + f24;
                    float f29 = fSin6 + f25;
                    if (i2 == iFloor - 1) {
                        this.LJIILIIL.reset();
                        this.LJIILIIL.LIZIZ(fCos5, fSin5);
                        this.LJIILIIL.LJIIL(f26, f27, f28, f29, fCos6, fSin6);
                        this.LJIILJJIL.LIZIZ(this.LJIILIIL);
                        C0EYK c0eyk = this.LJIILJJIL;
                        long jLIZLLL = c0eyk.LIZLLL(c0eyk.getLength() * 0.9999f);
                        this.LJIIL.LJIIL(f26, f27, f28, f29, C0EYM.LIZLLL(jLIZLLL), C0EYM.LJ(jLIZLLL));
                    } else {
                        this.LJIIL.LJIIL(f26, f27, f28, f29, fCos6, fSin6);
                    }
                }
                f22 += f21;
                i2++;
                fCos5 = fCos6;
                fSin5 = fSin6;
            }
            C0EYM c0eymLIZIZ2 = this.LIZLLL.LIZIZ(state);
            if (!(!C0EYM.LIZIZ(c0eymLIZIZ2.LIZ, C0EYM.LIZIZ))) {
                c0eymLIZIZ2 = null;
            }
            C0EYM c0eym2 = c0eymLIZIZ2;
            if (c0eym2 != null) {
                this.LJIIL.LJIJI(c0eym2.LIZ);
            }
            this.LJIIL.close();
        }
        C0ETO c0eto = this.LJIILL;
        if (c0eto != null) {
            c0eto.LIZ(this.LJIIL, state);
        }
        return this.LJIIL;
    }

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        this.LJIILL = C0ETQ.LIZ(contentsBefore);
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        String str2 = this.LIZIZ;
        if (str2 != null) {
            C369490ETw c369490ETw = null;
            if (c0euo != null) {
                c369490ETw = (C369490ETw) c0euo.LIZ(C0EUZ.LIZ(str, str2), Reflection.getOrCreateKotlinClass(C369490ETw.class));
            }
            boolean z = c369490ETw instanceof C0EU9;
            C0EUE.LJ(this.LIZLLL);
            this.LJIIJ.getClass();
            this.LJIIIZ.getClass();
            this.LJI.getClass();
            this.LJFF.getClass();
            this.LJII.getClass();
            this.LJIIIIZZ.getClass();
        }
    }

    public PolystarShape(String str, String str2, boolean z, AnimatedVector2 position, int i, AnimatedNumber innerRoundness, AnimatedNumber innerRadius, AnimatedNumber outerRadius, AnimatedNumber outerRoundness, AnimatedNumber rotation, AnimatedNumber points, byte b) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(innerRoundness, "innerRoundness");
        Intrinsics.checkNotNullParameter(innerRadius, "innerRadius");
        Intrinsics.checkNotNullParameter(outerRadius, "outerRadius");
        Intrinsics.checkNotNullParameter(outerRoundness, "outerRoundness");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(points, "points");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = position;
        this.LJ = i;
        this.LJFF = innerRoundness;
        this.LJI = innerRadius;
        this.LJII = outerRadius;
        this.LJIIIIZZ = outerRoundness;
        this.LJIIIZ = rotation;
        this.LJIIJ = points;
        this.LJIIJJI = b;
        this.LJIIL = C0F8Z.LIZ();
        this.LJIILIIL = C0F8Z.LIZ();
        this.LJIILJJIL = C0EU8.LIZ();
    }

    public PolystarShape(int i, String str, String str2, boolean z, AnimatedVector2 animatedVector2, int i2, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, AnimatedNumber animatedNumber3, AnimatedNumber animatedNumber4, AnimatedNumber animatedNumber5, AnimatedNumber animatedNumber6, StarType starType) {
        if (3072 != (i & 3072)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3072, PolystarShape$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = false;
        } else {
            this.LIZJ = z;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = C0EUE.LIZJ(AnimatedVector2.Companion);
        } else {
            this.LIZLLL = animatedVector2;
        }
        if ((i & 16) == 0) {
            this.LJ = 1;
        } else {
            this.LJ = i2;
        }
        if ((i & 32) == 0) {
            this.LJFF = C0EU7.LIZLLL(AnimatedNumber.Companion);
        } else {
            this.LJFF = animatedNumber;
        }
        if ((i & 64) == 0) {
            this.LJI = C0EU7.LIZIZ(AnimatedNumber.Companion);
        } else {
            this.LJI = animatedNumber2;
        }
        if ((i & 128) == 0) {
            this.LJII = C0EU7.LIZIZ(AnimatedNumber.Companion);
        } else {
            this.LJII = animatedNumber3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = C0EU7.LIZLLL(AnimatedNumber.Companion);
        } else {
            this.LJIIIIZZ = animatedNumber4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = C0EU7.LIZJ(AnimatedNumber.Companion);
        } else {
            this.LJIIIZ = animatedNumber5;
        }
        this.LJIIJ = animatedNumber6;
        this.LJIIJJI = starType.LIZ;
        this.LJIIL = C0F8Z.LIZ();
        this.LJIILIIL = C0F8Z.LIZ();
        this.LJIILJJIL = C0EU8.LIZ();
        this.LJIILL = null;
    }
}
