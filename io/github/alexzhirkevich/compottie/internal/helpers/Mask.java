package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C0EUP;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Mask {
    public static final Companion Companion = new Companion();
    public final boolean LIZ;
    public final AnimatedShape LIZIZ;
    public final AnimatedNumber LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;
    public final AnimatedNumber LJFF;

    public static final class Companion {
        public final KSerializer<Mask> serializer() {
            return C0EUP.LIZ;
        }
    }

    public final Mask LIZ() {
        AnimatedShape animatedShapeCopy;
        AnimatedNumber animatedNumberLJIIIIZZ;
        boolean z = this.LIZ;
        AnimatedShape animatedShape = this.LIZIZ;
        AnimatedNumber animatedNumberLJIIIIZZ2 = null;
        if (animatedShape != null) {
            animatedShapeCopy = animatedShape.copy();
        } else {
            animatedShapeCopy = null;
        }
        AnimatedNumber animatedNumber = this.LIZJ;
        if (animatedNumber != null) {
            animatedNumberLJIIIIZZ = animatedNumber.LJIIIIZZ();
        } else {
            animatedNumberLJIIIIZZ = null;
        }
        String str = this.LIZLLL;
        AnimatedNumber animatedNumber2 = this.LJFF;
        if (animatedNumber2 != null) {
            animatedNumberLJIIIIZZ2 = animatedNumber2.LJIIIIZZ();
        }
        return new Mask(z, animatedShapeCopy, animatedNumberLJIIIIZZ, str, animatedNumberLJIIIIZZ2);
    }

    public Mask(boolean z, AnimatedShape animatedShape, AnimatedNumber animatedNumber, String mode, AnimatedNumber animatedNumber2) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.LIZ = z;
        this.LIZIZ = animatedShape;
        this.LIZJ = animatedNumber;
        this.LIZLLL = mode;
        this.LJ = null;
        this.LJFF = animatedNumber2;
    }

    public Mask(int i, boolean z, AnimatedShape animatedShape, AnimatedNumber animatedNumber, String str, Boolean bool, AnimatedNumber animatedNumber2) {
        AnimatedShape animatedShape2;
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EUP.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = false;
        } else {
            this.LIZ = z;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = animatedShape;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = animatedNumber;
        }
        if ((i & 8) == 0) {
            MaskMode.Companion.getClass();
            this.LIZLLL = MaskMode.LJ;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = bool;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = animatedNumber2;
        }
        Boolean bool2 = this.LJ;
        if (bool2 != null && (animatedShape2 = this.LIZIZ) != null) {
            animatedShape2.LJ(bool2.booleanValue());
        }
    }
}
