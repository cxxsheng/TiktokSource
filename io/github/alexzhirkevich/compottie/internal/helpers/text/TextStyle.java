package io.github.alexzhirkevich.compottie.internal.helpers.text;

import X.C369690EUq;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TextStyle {
    public static final Companion Companion = new Companion();
    public final AnimatedNumber LIZ;
    public final AnimatedColor LIZIZ;
    public final AnimatedNumber LIZJ;
    public final AnimatedNumber LIZLLL;
    public final AnimatedNumber LJ;
    public final AnimatedNumber LJFF;
    public final AnimatedColor LJI;
    public final AnimatedNumber LJII;
    public final AnimatedNumber LJIIIIZZ;
    public final AnimatedNumber LJIIIZ;
    public final AnimatedNumber LJIIJ;
    public final AnimatedNumber LJIIJJI;
    public final AnimatedNumber LJIIL;
    public final AnimatedNumber LJIILIIL;

    public static final class Companion {
        public final KSerializer<TextStyle> serializer() {
            return C369690EUq.LIZ;
        }
    }

    public TextStyle() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public TextStyle(AnimatedNumber animatedNumber, AnimatedColor animatedColor, AnimatedNumber animatedNumber2, AnimatedNumber animatedNumber3, AnimatedNumber animatedNumber4, AnimatedNumber animatedNumber5, AnimatedColor animatedColor2, AnimatedNumber animatedNumber6, AnimatedNumber animatedNumber7, AnimatedNumber animatedNumber8, AnimatedNumber animatedNumber9, AnimatedNumber animatedNumber10, AnimatedNumber animatedNumber11, AnimatedNumber animatedNumber12) {
        this.LIZ = animatedNumber;
        this.LIZIZ = animatedColor;
        this.LIZJ = animatedNumber2;
        this.LIZLLL = animatedNumber3;
        this.LJ = animatedNumber4;
        this.LJFF = animatedNumber5;
        this.LJI = animatedColor2;
        this.LJII = animatedNumber6;
        this.LJIIIIZZ = animatedNumber7;
        this.LJIIIZ = animatedNumber8;
        this.LJIIJ = animatedNumber9;
        this.LJIIJJI = animatedNumber10;
        this.LJIIL = animatedNumber11;
        this.LJIILIIL = animatedNumber12;
    }

    public TextStyle(int i, AnimatedNumber animatedNumber, AnimatedColor animatedColor, AnimatedNumber animatedNumber2, AnimatedNumber animatedNumber3, AnimatedNumber animatedNumber4, AnimatedNumber animatedNumber5, AnimatedColor animatedColor2, AnimatedNumber animatedNumber6, AnimatedNumber animatedNumber7, AnimatedNumber animatedNumber8, AnimatedNumber animatedNumber9, AnimatedNumber animatedNumber10, AnimatedNumber animatedNumber11, AnimatedNumber animatedNumber12) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C369690EUq.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = animatedNumber;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = animatedColor;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = animatedNumber2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = animatedNumber3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = animatedNumber4;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = animatedNumber5;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = animatedColor2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = animatedNumber6;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = animatedNumber7;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = animatedNumber8;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = animatedNumber9;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = animatedNumber10;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = animatedNumber11;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = animatedNumber12;
        }
    }
}
