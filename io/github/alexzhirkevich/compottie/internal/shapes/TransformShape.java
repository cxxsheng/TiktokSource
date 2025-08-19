package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0EU7;
import X.C0EUE;
import X.C0EUG;
import X.C0EUO;
import X.C0EUU;
import X.C0EUZ;
import X.C0EV2;
import X.C369490ETw;
import X.C370240EWt;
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
public final class TransformShape extends C0EUU implements Shape {
    public static final Companion Companion = new Companion();
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;
    public final AnimatedVector2 LJIIIIZZ;
    public final AnimatedVector2 LJIIIZ;
    public final AnimatedVector2 LJIIJ;
    public final AnimatedNumber LJIIJJI;
    public final AnimatedNumber LJIIL;
    public final AnimatedNumber LJIILIIL;
    public final AnimatedNumber LJIILJJIL;
    public final AnimatedNumber LJIILL;
    public final AnimatedNumber LJIILLIIL;
    public final AnimatedNumber LJIIZILJ;

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
    }

    public static final class Companion {
        public final KSerializer<TransformShape> serializer() {
            return TransformShape$$serializer.LIZ;
        }
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final boolean LIZ() {
        return this.LJII;
    }

    @Override // X.C0EUU
    public final AnimatedVector2 LIZLLL() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJ() {
        return this.LJIILL;
    }

    @Override // X.C0EUU
    public final AnimatedVector2 LJJI() {
        return this.LJIIIZ;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIFFI() {
        return this.LJIIJJI;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJII() {
        return this.LJIIL;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIII() {
        return this.LJIILIIL;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIIJ() {
        return this.LJIILJJIL;
    }

    @Override // X.C0EUU
    public final AnimatedVector2 LJJIIJZLJL() {
        return this.LJIIJ;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIIZ() {
        return this.LJIILLIIL;
    }

    @Override // X.C0EUU
    public final AnimatedNumber LJJIIZI() {
        return this.LJIIZILJ;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LJI;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TransformShape() {
        AnimatedVector2.Companion companion = AnimatedVector2.Companion;
        AnimatedVector2.Default defaultLIZIZ = C0EUE.LIZIZ(companion);
        AnimatedVector2.Default defaultLIZJ = C0EUE.LIZJ(companion);
        AnimatedVector2.Default defaultLIZLLL = C0EUE.LIZLLL(companion);
        AnimatedNumber.Companion companion2 = AnimatedNumber.Companion;
        this(null, null, false, defaultLIZIZ, defaultLIZJ, defaultLIZLLL, C0EU7.LIZJ(companion2), null, null, null, C0EU7.LIZ(companion2), C0EU7.LJ(companion2), C0EU7.LJFF(companion2));
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final Shape LIZIZ() {
        AnimatedNumber animatedNumberLJIIIIZZ;
        AnimatedNumber animatedNumberLJIIIIZZ2;
        String str = this.LJFF;
        String str2 = this.LJI;
        boolean z = this.LJII;
        AnimatedVector2 animatedVector2LJIIIIZZ = this.LJIIIIZZ.LJIIIIZZ();
        AnimatedVector2 animatedVector2LJIIIIZZ2 = this.LJIIIZ.LJIIIIZZ();
        AnimatedVector2 animatedVector2LJIIIIZZ3 = this.LJIIJ.LJIIIIZZ();
        AnimatedNumber animatedNumberLJIIIIZZ3 = this.LJIIJJI.LJIIIIZZ();
        AnimatedNumber animatedNumber = this.LJIIL;
        AnimatedNumber animatedNumberLJIIIIZZ4 = null;
        if (animatedNumber != null) {
            animatedNumberLJIIIIZZ = animatedNumber.LJIIIIZZ();
        } else {
            animatedNumberLJIIIIZZ = null;
        }
        AnimatedNumber animatedNumber2 = this.LJIILIIL;
        if (animatedNumber2 != null) {
            animatedNumberLJIIIIZZ2 = animatedNumber2.LJIIIIZZ();
        } else {
            animatedNumberLJIIIIZZ2 = null;
        }
        AnimatedNumber animatedNumber3 = this.LJIILJJIL;
        if (animatedNumber3 != null) {
            animatedNumberLJIIIIZZ4 = animatedNumber3.LJIIIIZZ();
        }
        return new TransformShape(str, str2, z, animatedVector2LJIIIIZZ, animatedVector2LJIIIIZZ2, animatedVector2LJIIIIZZ3, animatedNumberLJIIIIZZ3, animatedNumberLJIIIIZZ, animatedNumberLJIIIIZZ2, animatedNumberLJIIIIZZ4, this.LJIILL.LJIIIIZZ(), this.LJIILLIIL.LJIIIIZZ(), this.LJIIZILJ.LJIIIIZZ());
    }

    @Override // X.C0EUU
    public final boolean LJIJ(C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Boolean) C370240EWt.LIZ(null, state, Boolean.valueOf(this.LJII))).booleanValue();
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        String str2 = this.LJI;
        if (str2 != null && c0euo != null) {
            c0euo.LIZ(C0EUZ.LIZ(str, str2), Reflection.getOrCreateKotlinClass(C369490ETw.class));
        }
    }

    public TransformShape(String str, String str2, boolean z, AnimatedVector2 anchorPoint, AnimatedVector2 position, AnimatedVector2 scale, AnimatedNumber rotation, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, AnimatedNumber animatedNumber3, AnimatedNumber opacity, AnimatedNumber skew, AnimatedNumber skewAxis) {
        Intrinsics.checkNotNullParameter(anchorPoint, "anchorPoint");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(opacity, "opacity");
        Intrinsics.checkNotNullParameter(skew, "skew");
        Intrinsics.checkNotNullParameter(skewAxis, "skewAxis");
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = z;
        this.LJIIIIZZ = anchorPoint;
        this.LJIIIZ = position;
        this.LJIIJ = scale;
        this.LJIIJJI = rotation;
        this.LJIIL = animatedNumber;
        this.LJIILIIL = animatedNumber2;
        this.LJIILJJIL = animatedNumber3;
        this.LJIILL = opacity;
        this.LJIILLIIL = skew;
        this.LJIIZILJ = skewAxis;
    }

    public TransformShape(int i, String str, String str2, boolean z, AnimatedVector2 animatedVector2, AnimatedVector2 animatedVector22, AnimatedVector2 animatedVector23, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, AnimatedNumber animatedNumber3, AnimatedNumber animatedNumber4, AnimatedNumber animatedNumber5, AnimatedNumber animatedNumber6, AnimatedNumber animatedNumber7) {
        AnimatedNumber animatedNumber8 = animatedNumber5;
        AnimatedNumber animatedNumber9 = animatedNumber7;
        AnimatedNumber animatedNumber10 = animatedNumber6;
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, TransformShape$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str;
        }
        if ((i & 2) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str2;
        }
        if ((i & 4) == 0) {
            this.LJII = false;
        } else {
            this.LJII = z;
        }
        this.LJIIIIZZ = (i & 8) == 0 ? C0EUE.LIZIZ(AnimatedVector2.Companion) : animatedVector2;
        this.LJIIIZ = (i & 16) == 0 ? C0EUE.LIZJ(AnimatedVector2.Companion) : animatedVector22;
        this.LJIIJ = (i & 32) == 0 ? C0EUE.LIZLLL(AnimatedVector2.Companion) : animatedVector23;
        this.LJIIJJI = (i & 64) == 0 ? C0EU7.LIZJ(AnimatedNumber.Companion) : animatedNumber;
        if ((i & 128) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = animatedNumber2;
        }
        if ((i & 256) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = animatedNumber3;
        }
        if ((i & 512) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = animatedNumber4;
        }
        this.LJIILL = (i & 1024) == 0 ? C0EU7.LIZ(AnimatedNumber.Companion) : animatedNumber8;
        this.LJIILLIIL = (i & 2048) == 0 ? C0EU7.LJ(AnimatedNumber.Companion) : animatedNumber10;
        this.LJIIZILJ = (i & 4096) == 0 ? C0EU7.LJFF(AnimatedNumber.Companion) : animatedNumber9;
    }
}
