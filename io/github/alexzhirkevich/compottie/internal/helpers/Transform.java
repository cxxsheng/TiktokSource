package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C0EU7;
import X.C0EUC;
import X.C0EUE;
import X.C0EUU;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Transform extends C0EUU {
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
    public final AnimatedNumber LJIILJJIL;

    public Transform() {
        this(0);
    }

    public static final class Companion {
        public final KSerializer<Transform> serializer() {
            return C0EUC.LIZ;
        }
    }

    @Override // X.C0EUU
    public final AnimatedVector2 LIZLLL() {
        return this.LJFF;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJ() {
        return this.LJIIL;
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
    public final AnimatedNumber LJJII() {
        return this.LJIIIZ;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIII() {
        return this.LJIIJ;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIIJ() {
        return this.LJIIJJI;
    }

    @Override // X.C0EUU
    public final AnimatedVector2 LJJIIJZLJL() {
        return this.LJII;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIIZ() {
        return this.LJIILIIL;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIIZI() {
        return this.LJIILJJIL;
    }

    public final Transform LJJIJIIJI() {
        AnimatedNumber animatedNumberLJIIIIZZ;
        AnimatedNumber animatedNumberLJIIIIZZ2;
        AnimatedVector2 animatedVector2LJIIIIZZ = this.LJFF.LJIIIIZZ();
        AnimatedVector2 animatedVector2LJIIIIZZ2 = this.LJI.LJIIIIZZ();
        AnimatedVector2 animatedVector2LJIIIIZZ3 = this.LJII.LJIIIIZZ();
        AnimatedNumber animatedNumberLJIIIIZZ3 = this.LJIIIIZZ.LJIIIIZZ();
        AnimatedNumber animatedNumber = this.LJIIIZ;
        AnimatedNumber animatedNumberLJIIIIZZ4 = null;
        if (animatedNumber != null) {
            animatedNumberLJIIIIZZ = animatedNumber.LJIIIIZZ();
        } else {
            animatedNumberLJIIIIZZ = null;
        }
        AnimatedNumber animatedNumber2 = this.LJIIJ;
        if (animatedNumber2 != null) {
            animatedNumberLJIIIIZZ2 = animatedNumber2.LJIIIIZZ();
        } else {
            animatedNumberLJIIIIZZ2 = null;
        }
        AnimatedNumber animatedNumber3 = this.LJIIJJI;
        if (animatedNumber3 != null) {
            animatedNumberLJIIIIZZ4 = animatedNumber3.LJIIIIZZ();
        }
        return new Transform(animatedVector2LJIIIIZZ, animatedVector2LJIIIIZZ2, animatedVector2LJIIIIZZ3, animatedNumberLJIIIIZZ3, animatedNumberLJIIIIZZ, animatedNumberLJIIIIZZ2, animatedNumberLJIIIIZZ4, this.LJIIL.LJIIIIZZ(), this.LJIILIIL.LJIIIIZZ(), this.LJIILJJIL.LJIIIIZZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Transform(int i) {
        AnimatedVector2.Companion companion = AnimatedVector2.Companion;
        AnimatedVector2.Default defaultLIZIZ = C0EUE.LIZIZ(companion);
        AnimatedVector2.Default defaultLIZJ = C0EUE.LIZJ(companion);
        AnimatedVector2.Default defaultLIZLLL = C0EUE.LIZLLL(companion);
        AnimatedNumber.Companion companion2 = AnimatedNumber.Companion;
        this(defaultLIZIZ, defaultLIZJ, defaultLIZLLL, C0EU7.LIZJ(companion2), null, null, null, C0EU7.LIZ(companion2), C0EU7.LJ(companion2), C0EU7.LJFF(companion2));
    }

    public Transform(AnimatedVector2 anchorPoint, AnimatedVector2 position, AnimatedVector2 scale, AnimatedNumber rotation, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, AnimatedNumber animatedNumber3, AnimatedNumber opacity, AnimatedNumber skew, AnimatedNumber skewAxis) {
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
        this.LJIIIZ = animatedNumber;
        this.LJIIJ = animatedNumber2;
        this.LJIIJJI = animatedNumber3;
        this.LJIIL = opacity;
        this.LJIILIIL = skew;
        this.LJIILJJIL = skewAxis;
    }

    public Transform(int i, AnimatedVector2 animatedVector2, AnimatedVector2 animatedVector22, AnimatedVector2 animatedVector23, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, AnimatedNumber animatedNumber3, AnimatedNumber animatedNumber4, AnimatedNumber animatedNumber5, AnimatedNumber animatedNumber6, AnimatedNumber animatedNumber7) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EUC.LIZIZ);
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
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = animatedNumber2;
        }
        if ((i & 32) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = animatedNumber3;
        }
        if ((i & 64) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = animatedNumber4;
        }
        if ((i & 128) == 0) {
            this.LJIIL = C0EU7.LIZ(AnimatedNumber.Companion);
        } else {
            this.LJIIL = animatedNumber5;
        }
        if ((i & 256) == 0) {
            this.LJIILIIL = C0EU7.LJ(AnimatedNumber.Companion);
        } else {
            this.LJIILIIL = animatedNumber6;
        }
        if ((i & 512) == 0) {
            this.LJIILJJIL = C0EU7.LJFF(AnimatedNumber.Companion);
        } else {
            this.LJIILJJIL = animatedNumber7;
        }
    }
}
