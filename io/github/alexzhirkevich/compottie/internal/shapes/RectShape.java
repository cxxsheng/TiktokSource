package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ETO;
import X.C0ETQ;
import X.C0EU5;
import X.C0EUE;
import X.C0EUG;
import X.C0EUO;
import X.C0EUZ;
import X.C0EV2;
import X.C0EYM;
import X.C0F8Q;
import X.C0F8Z;
import X.C0FJY;
import X.C369490ETw;
import X.C370240EWt;
import X.C370530EXw;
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
public final class RectShape implements Shape, InterfaceC369390ETm {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final AnimatedVector2 LJ;
    public final AnimatedVector2 LJFF;
    public final AnimatedNumber LJI;
    public final C0FJY LJII;
    public C0ETO LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<RectShape> serializer() {
            return RectShape$$serializer.LIZ;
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
        AnimatedNumber animatedNumberLJIIIIZZ;
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        boolean z = this.LIZJ;
        int i = this.LIZLLL;
        AnimatedVector2 animatedVector2LJIIIIZZ = this.LJ.LJIIIIZZ();
        AnimatedVector2 animatedVector2LJIIIIZZ2 = this.LJFF.LJIIIIZZ();
        AnimatedNumber animatedNumber = this.LJI;
        if (animatedNumber != null) {
            animatedNumberLJIIIIZZ = animatedNumber.LJIIIIZZ();
        } else {
            animatedNumberLJIIIIZZ = null;
        }
        return new RectShape(str, str2, z, i, animatedVector2LJIIIIZZ, animatedVector2LJIIIIZZ2, animatedNumberLJIIIIZZ);
    }

    @Override // X.InterfaceC369390ETm
    public final C0F8Q LIZJ(C0EV2 state) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(state, "state");
        if (((Boolean) C370240EWt.LIZ(null, state, Boolean.valueOf(this.LIZJ))).booleanValue()) {
            this.LJII.reset();
            return this.LJII;
        }
        this.LJII.reset();
        long j = this.LJ.LIZIZ(state).LIZ;
        long j2 = this.LJFF.LIZIZ(state).LIZ;
        AnimatedNumber animatedNumber = this.LJI;
        if (animatedNumber != null) {
            fFloatValue = animatedNumber.LIZIZ(state).floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        float fLIZLLL = C0EYM.LIZLLL(j2) / 2.0f;
        float fLJ = C0EYM.LJ(j2) / 2.0f;
        float fMin = (float) Math.min(fLIZLLL, fLJ);
        if (fFloatValue > fMin) {
            fFloatValue = fMin;
        }
        this.LJII.LIZIZ(C0EYM.LIZLLL(j) + fLIZLLL, (C0EYM.LJ(j) - fLJ) + fFloatValue);
        this.LJII.LJIILJJIL(C0EYM.LIZLLL(j) + fLIZLLL, (C0EYM.LJ(j) + fLJ) - fFloatValue);
        if (fFloatValue > 0.0f) {
            float f = 2 * fFloatValue;
            this.LJII.LJIILLIIL(new C370530EXw((C0EYM.LIZLLL(j) + fLIZLLL) - f, (C0EYM.LJ(j) + fLJ) - f, C0EYM.LIZLLL(j) + fLIZLLL, C0EYM.LJ(j) + fLJ), 0.0f);
        }
        this.LJII.LJIILJJIL((C0EYM.LIZLLL(j) - fLIZLLL) + fFloatValue, C0EYM.LJ(j) + fLJ);
        if (fFloatValue > 0.0f) {
            float f2 = 2 * fFloatValue;
            this.LJII.LJIILLIIL(new C370530EXw(C0EYM.LIZLLL(j) - fLIZLLL, (C0EYM.LJ(j) + fLJ) - f2, (C0EYM.LIZLLL(j) - fLIZLLL) + f2, C0EYM.LJ(j) + fLJ), 90.0f);
        }
        this.LJII.LJIILJJIL(C0EYM.LIZLLL(j) - fLIZLLL, (C0EYM.LJ(j) - fLJ) + fFloatValue);
        if (fFloatValue > 0.0f) {
            float f3 = 2 * fFloatValue;
            this.LJII.LJIILLIIL(new C370530EXw(C0EYM.LIZLLL(j) - fLIZLLL, C0EYM.LJ(j) - fLJ, (C0EYM.LIZLLL(j) - fLIZLLL) + f3, (C0EYM.LJ(j) - fLJ) + f3), 180.0f);
        }
        this.LJII.LJIILJJIL((C0EYM.LIZLLL(j) + fLIZLLL) - fFloatValue, C0EYM.LJ(j) - fLJ);
        if (fFloatValue > 0.0f) {
            float f4 = 2 * fFloatValue;
            this.LJII.LJIILLIIL(new C370530EXw((C0EYM.LIZLLL(j) + fLIZLLL) - f4, C0EYM.LJ(j) - fLJ, C0EYM.LIZLLL(j) + fLIZLLL, (C0EYM.LJ(j) - fLJ) + f4), 270.0f);
        }
        this.LJII.close();
        C0ETO c0eto = this.LJIIIIZZ;
        if (c0eto != null) {
            c0eto.LIZ(this.LJII, state);
        }
        return this.LJII;
    }

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        this.LJIIIIZZ = C0ETQ.LIZ(contentsBefore);
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        String str2 = this.LIZIZ;
        if (str2 != null) {
            C369490ETw c369490ETw = null;
            if (c0euo != null) {
                c369490ETw = (C369490ETw) c0euo.LIZ(C0EUZ.LIZ(str, str2), Reflection.getOrCreateKotlinClass(C369490ETw.class));
            }
            boolean z = c369490ETw instanceof C0EU5;
            C0EUE.LJ(this.LJ);
            C0EUE.LJFF(this.LJFF);
            AnimatedNumber animatedNumber = this.LJI;
            if (animatedNumber != null) {
                animatedNumber.getClass();
            }
        }
    }

    public RectShape(String str, String str2, boolean z, int i, AnimatedVector2 position, AnimatedVector2 size, AnimatedNumber animatedNumber) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = position;
        this.LJFF = size;
        this.LJI = animatedNumber;
        this.LJII = C0F8Z.LIZ();
    }

    public RectShape(int i, String str, String str2, boolean z, int i2, AnimatedVector2 animatedVector2, AnimatedVector2 animatedVector22, AnimatedNumber animatedNumber) {
        if (32 != (i & 32)) {
            PluginExceptionsKt.throwMissingFieldException(i, 32, RectShape$$serializer.LIZIZ);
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
            this.LIZLLL = 1;
        } else {
            this.LIZLLL = i2;
        }
        if ((i & 16) == 0) {
            this.LJ = C0EUE.LIZJ(AnimatedVector2.Companion);
        } else {
            this.LJ = animatedVector2;
        }
        this.LJFF = animatedVector22;
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = animatedNumber;
        }
        this.LJII = C0F8Z.LIZ();
        this.LJIIIIZZ = null;
    }
}
