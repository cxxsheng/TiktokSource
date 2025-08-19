package io.github.alexzhirkevich.compottie.internal.animation;

import X.C0EU7;
import X.C0EUB;
import X.C0EUE;
import X.C0EUU;
import X.C0EUV;
import X.C0EUY;
import X.C0EV2;
import X.C0EX3;
import X.C0EYM;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RepeaterTransform extends C0EUU {
    public static final Companion Companion = new Companion();
    public final AnimatedVector2 LJFF;
    public final AnimatedVector2 LJI;
    public final AnimatedVector2 LJII;
    public final AnimatedNumber LJIIIIZZ;
    public final AnimatedNumber LJIIIZ;
    public final AnimatedNumber LJIIJ;
    public final AnimatedNumber LJIIJJI;
    public final AnimatedNumber LJIIL;
    public final AnimatedNumber LJIILIIL;

    public RepeaterTransform() {
        this(0);
    }

    public static final class Companion {
        public final KSerializer<RepeaterTransform> serializer() {
            return C0EUB.LIZ;
        }
    }

    @Override // X.C0EUU
    public final AnimatedVector2 LIZLLL() {
        return this.LJFF;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJ() {
        return this.LJIIIZ;
    }

    @Override // X.C0EUU
    public final AnimatedVector2 LJJI() {
        return this.LJI;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIFFI() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0EUU
    public final AnimatedVector2 LJJIIJZLJL() {
        return this.LJII;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIIZ() {
        return this.LJIIJ;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIIZI() {
        return this.LJIIJJI;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RepeaterTransform(int i) {
        AnimatedVector2.Companion companion = AnimatedVector2.Companion;
        AnimatedVector2.Default defaultLIZIZ = C0EUE.LIZIZ(companion);
        AnimatedVector2.Default defaultLIZJ = C0EUE.LIZJ(companion);
        AnimatedVector2.Default defaultLIZLLL = C0EUE.LIZLLL(companion);
        AnimatedNumber.Companion companion2 = AnimatedNumber.Companion;
        this(defaultLIZIZ, defaultLIZJ, defaultLIZLLL, C0EU7.LIZJ(companion2), C0EU7.LIZ(companion2), C0EU7.LJ(companion2), C0EU7.LJFF(companion2), null, null);
    }

    public final float[] LJJIJIIJI(C0EV2 state, float f) {
        Intrinsics.checkNotNullParameter(state, "state");
        C0EUV.LIZ(this.LIZ);
        long j = this.LJI.LIZIZ(state).LIZ;
        C0EUV.LJFF(this.LIZ, C0EYM.LIZLLL(j) * f, C0EYM.LJ(j) * f);
        AnimatedVector2 animatedVector2 = this.LJII;
        List<Float> list = C0EUE.LIZ;
        Intrinsics.checkNotNullParameter(animatedVector2, "<this>");
        long j2 = animatedVector2.LIZIZ(state).LIZ;
        long jLIZ = C0EX3.LIZ(C0EYM.LIZLLL(j2) / 100.0f, C0EYM.LJ(j2) / 100.0f);
        double d = f;
        C0EUV.LJ(this.LIZ, (float) Math.pow(C0EYM.LIZLLL(jLIZ), d), (float) Math.pow(C0EYM.LJ(jLIZ), d));
        float fFloatValue = this.LJIIIIZZ.LIZIZ(state).floatValue();
        long j3 = this.LJFF.LIZIZ(state).LIZ;
        C0EUY.LJIIIIZZ(this.LIZ, C0EYM.LIZLLL(j3), C0EYM.LJ(j3));
        C0EUV.LIZLLL(fFloatValue * f, this.LIZ);
        C0EUY.LJIIIIZZ(this.LIZ, -C0EYM.LIZLLL(j3), -C0EYM.LJ(j3));
        return this.LIZ;
    }

    public RepeaterTransform(AnimatedVector2 anchorPoint, AnimatedVector2 position, AnimatedVector2 scale, AnimatedNumber rotation, AnimatedNumber opacity, AnimatedNumber skew, AnimatedNumber skewAxis, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2) {
        Intrinsics.checkNotNullParameter(anchorPoint, "anchorPoint");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(opacity, "opacity");
        Intrinsics.checkNotNullParameter(skew, "skew");
        Intrinsics.checkNotNullParameter(skewAxis, "skewAxis");
        this.LJFF = anchorPoint;
        this.LJI = position;
        this.LJII = scale;
        this.LJIIIIZZ = rotation;
        this.LJIIIZ = opacity;
        this.LJIIJ = skew;
        this.LJIIJJI = skewAxis;
        this.LJIIL = animatedNumber;
        this.LJIILIIL = animatedNumber2;
    }

    public RepeaterTransform(int i, AnimatedVector2 animatedVector2, AnimatedVector2 animatedVector22, AnimatedVector2 animatedVector23, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, AnimatedNumber animatedNumber3, AnimatedNumber animatedNumber4, AnimatedNumber animatedNumber5, AnimatedNumber animatedNumber6) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EUB.LIZIZ);
        }
        this.LJFF = (i & 1) == 0 ? C0EUE.LIZIZ(AnimatedVector2.Companion) : animatedVector2;
        if ((i & 2) == 0) {
            this.LJI = C0EUE.LIZJ(AnimatedVector2.Companion);
        } else {
            this.LJI = animatedVector22;
        }
        if ((i & 4) == 0) {
            this.LJII = C0EUE.LIZLLL(AnimatedVector2.Companion);
        } else {
            this.LJII = animatedVector23;
        }
        if ((i & 8) == 0) {
            this.LJIIIIZZ = C0EU7.LIZJ(AnimatedNumber.Companion);
        } else {
            this.LJIIIIZZ = animatedNumber;
        }
        if ((i & 16) == 0) {
            this.LJIIIZ = C0EU7.LIZ(AnimatedNumber.Companion);
        } else {
            this.LJIIIZ = animatedNumber2;
        }
        if ((i & 32) == 0) {
            this.LJIIJ = C0EU7.LJ(AnimatedNumber.Companion);
        } else {
            this.LJIIJ = animatedNumber3;
        }
        if ((i & 64) == 0) {
            this.LJIIJJI = C0EU7.LJFF(AnimatedNumber.Companion);
        } else {
            this.LJIIJJI = animatedNumber4;
        }
        if ((i & 128) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = animatedNumber5;
        }
        if ((i & 256) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = animatedNumber6;
        }
    }
}
