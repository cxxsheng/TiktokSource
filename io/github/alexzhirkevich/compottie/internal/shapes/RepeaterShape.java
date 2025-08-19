package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ESY;
import X.C0EU7;
import X.C0EUA;
import X.C0EUF;
import X.C0EUG;
import X.C0EUH;
import X.C0EUO;
import X.C0EUV;
import X.C0EUY;
import X.C0EUZ;
import X.C0EV2;
import X.C0EYJ;
import X.C0F8Q;
import X.C0F8Z;
import X.C0FJY;
import X.C369490ETw;
import X.C369590EUg;
import X.InterfaceC369390ETm;
import X.InterfaceC388360F4l;
import Y.AObjectS299S0100000_8;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import io.github.alexzhirkevich.compottie.internal.animation.RepeaterTransform;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RepeaterShape implements Shape, C0EUH, C0EUF, InterfaceC369390ETm {
    public static final Companion Companion = new Companion();
    public final AnimatedNumber LIZ;
    public final AnimatedNumber LIZIZ;
    public final RepeaterTransform LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public C0EUA LJI;
    public final C0FJY LJII;
    public final float[] LJIIIIZZ;
    public C369490ETw LJIIIZ;

    public static final class Companion {
        public final KSerializer<RepeaterShape> serializer() {
            return RepeaterShape$$serializer.LIZ;
        }
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final boolean LIZ() {
        return this.LJFF;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LIZLLL;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final Shape LIZIZ() {
        AnimatedNumber animatedNumberLJIIIIZZ;
        AnimatedNumber animatedNumberLJIIIIZZ2 = this.LIZ.LJIIIIZZ();
        AnimatedNumber animatedNumberLJIIIIZZ3 = this.LIZIZ.LJIIIIZZ();
        RepeaterTransform repeaterTransform = this.LIZJ;
        repeaterTransform.getClass();
        AnimatedVector2 animatedVector2LJIIIIZZ = repeaterTransform.LJFF.LJIIIIZZ();
        AnimatedVector2 animatedVector2LJIIIIZZ2 = repeaterTransform.LJI.LJIIIIZZ();
        AnimatedVector2 animatedVector2LJIIIIZZ3 = repeaterTransform.LJII.LJIIIIZZ();
        AnimatedNumber animatedNumberLJIIIIZZ4 = repeaterTransform.LJIIIIZZ.LJIIIIZZ();
        AnimatedNumber animatedNumberLJIIIIZZ5 = repeaterTransform.LJIIIZ.LJIIIIZZ();
        AnimatedNumber animatedNumberLJIIIIZZ6 = repeaterTransform.LJIIJ.LJIIIIZZ();
        AnimatedNumber animatedNumberLJIIIIZZ7 = repeaterTransform.LJIIJJI.LJIIIIZZ();
        AnimatedNumber animatedNumber = repeaterTransform.LJIIL;
        AnimatedNumber animatedNumberLJIIIIZZ8 = null;
        if (animatedNumber != null) {
            animatedNumberLJIIIIZZ = animatedNumber.LJIIIIZZ();
        } else {
            animatedNumberLJIIIIZZ = null;
        }
        AnimatedNumber animatedNumber2 = repeaterTransform.LJIILIIL;
        if (animatedNumber2 != null) {
            animatedNumberLJIIIIZZ8 = animatedNumber2.LJIIIIZZ();
        }
        return new RepeaterShape(animatedNumberLJIIIIZZ2, animatedNumberLJIIIIZZ3, new RepeaterTransform(animatedVector2LJIIIIZZ, animatedVector2LJIIIIZZ2, animatedVector2LJIIIIZZ3, animatedNumberLJIIIIZZ4, animatedNumberLJIIIIZZ5, animatedNumberLJIIIIZZ6, animatedNumberLJIIIIZZ7, animatedNumberLJIIIIZZ, animatedNumberLJIIIIZZ8), this.LIZLLL, this.LJ, this.LJFF);
    }

    @Override // X.C0EUH
    public final void LIZLLL(List<C0EUG> contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        if (this.LJI != null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(contents.indexOf(this));
        if (numValueOf.intValue() > 0 && 1 != 0) {
            int iIntValue = numValueOf.intValue();
            List listTake = CollectionsKt___CollectionsKt.take(contents, iIntValue);
            for (int i = 0; i < iIntValue; i++) {
                CollectionsKt__MutableCollectionsKt.removeFirst(contents);
            }
            this.LJI = new C0EUA(listTake, new AObjectS299S0100000_8(this, 27), null);
        }
    }

    @Override // X.InterfaceC369390ETm
    public final C0F8Q LIZJ(C0EV2 state) {
        C0F8Q c0f8qLIZJ;
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJII.reset();
        C0EUA c0eua = this.LJI;
        if (c0eua != null && (c0f8qLIZJ = c0eua.LIZJ(state)) != null) {
            float fFloatValue = this.LIZ.LIZIZ(state).floatValue();
            float fFloatValue2 = this.LIZIZ.LIZIZ(state).floatValue();
            for (int i = ((int) fFloatValue) - 1; -1 < i; i--) {
                C0EUV.LIZIZ(this.LJIIIIZZ, this.LIZJ.LJJIJIIJI(state, i + fFloatValue2));
                C0EYJ.LIZ(this.LJII, c0f8qLIZJ, this.LJIIIIZZ);
            }
            return this.LJII;
        }
        return this.LJII;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        C369490ETw c369490ETw;
        String str2 = this.LIZLLL;
        if (str2 != null) {
            if (c0euo != null) {
                c369490ETw = (C369490ETw) c0euo.LIZ(C0EUZ.LIZ(str, str2), Reflection.getOrCreateKotlinClass(C369490ETw.class));
            } else {
                c369490ETw = null;
            }
            this.LJIIIZ = c369490ETw;
        }
    }

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        C0EUA c0eua = this.LJI;
        if (c0eua != null) {
            c0eua.setContents(contentsBefore, contentsAfter);
        }
    }

    @Override // X.C0EUF
    public final void LJIJJLI(InterfaceC388360F4l drawScope, float[] parentMatrix, float f, C0EV2 state) {
        float fLJI;
        float fLJI2;
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        C0EUA c0eua = this.LJI;
        if (c0eua != null) {
            float fFloatValue = this.LIZ.LIZIZ(state).floatValue();
            float fFloatValue2 = this.LIZIZ.LIZIZ(state).floatValue();
            AnimatedNumber animatedNumber = this.LIZJ.LJIIL;
            if (animatedNumber != null) {
                fLJI = C0EU7.LJI(animatedNumber, state);
            } else {
                fLJI = 1.0f;
            }
            AnimatedNumber animatedNumber2 = this.LIZJ.LJIILIIL;
            if (animatedNumber2 != null) {
                fLJI2 = C0EU7.LJI(animatedNumber2, state);
            } else {
                fLJI2 = 1.0f;
            }
            for (int i = ((int) fFloatValue) - 1; -1 < i; i--) {
                C0EUV.LIZIZ(this.LJIIIIZZ, parentMatrix);
                float f2 = i;
                C0EUV.LIZJ(this.LJIIIIZZ, this.LIZJ.LJJIJIIJI(state, f2 + fFloatValue2));
                c0eua.LJIJJLI(drawScope, this.LJIIIIZZ, RangesKt___RangesKt.coerceIn(C0ESY.LIZ(fLJI, fLJI2, f2 / fFloatValue), 0.0f, 1.0f) * f, state);
            }
        }
    }

    @Override // X.C0EUF
    public final void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        C0EUA c0eua = this.LJI;
        if (c0eua != null) {
            c0eua.LJIILLIIL(drawScope, parentMatrix, z, state, outBounds);
        }
    }

    public RepeaterShape(AnimatedNumber copies, AnimatedNumber offset, RepeaterTransform transform, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(copies, "copies");
        Intrinsics.checkNotNullParameter(offset, "offset");
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.LIZ = copies;
        this.LIZIZ = offset;
        this.LIZJ = transform;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = z;
        this.LJII = C0F8Z.LIZ();
        this.LJIIIIZZ = C0EUY.LIZ();
    }

    public RepeaterShape(int i, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, RepeaterTransform repeaterTransform, String str, String str2, boolean z) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, RepeaterShape$$serializer.LIZIZ);
        }
        this.LIZ = animatedNumber;
        this.LIZIZ = (i & 2) == 0 ? new AnimatedNumber.Default(0.0f, null, null) : animatedNumber2;
        this.LIZJ = (i & 4) == 0 ? new RepeaterTransform(0) : repeaterTransform;
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        this.LJFF = (i & 32) == 0 ? false : z;
        this.LJI = null;
        this.LJII = C0F8Z.LIZ();
        this.LJIIIIZZ = C0EUY.LIZ();
        this.LJIIIZ = null;
    }
}
