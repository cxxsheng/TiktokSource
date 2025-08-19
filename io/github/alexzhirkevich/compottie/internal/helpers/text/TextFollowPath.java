package io.github.alexzhirkevich.compottie.internal.helpers.text;

import X.C369660EUn;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.helpers.Mask;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TextFollowPath {
    public static final Companion Companion = new Companion();
    public final Mask LIZ;
    public final AnimatedNumber LIZIZ;
    public final AnimatedNumber LIZJ;
    public final AnimatedNumber LIZLLL;
    public final AnimatedNumber LJ;
    public final AnimatedNumber LJFF;

    public static final class Companion {
        public final KSerializer<TextFollowPath> serializer() {
            return C369660EUn.LIZ;
        }
    }

    public TextFollowPath() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public TextFollowPath(int i, Mask mask, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, AnimatedNumber animatedNumber3, AnimatedNumber animatedNumber4, AnimatedNumber animatedNumber5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C369660EUn.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = mask;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = animatedNumber;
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
    }
}
