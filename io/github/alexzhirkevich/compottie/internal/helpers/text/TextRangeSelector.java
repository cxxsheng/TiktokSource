package io.github.alexzhirkevich.compottie.internal.helpers.text;

import X.C0ETI;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TextRangeSelector {
    public static final Companion Companion = new Companion();
    public final AnimatedNumber LIZ;
    public final byte LIZIZ;
    public final AnimatedNumber LIZJ;
    public final TextRangeUnits LIZLLL;
    public final AnimatedNumber LJ;
    public final AnimatedNumber LJFF;

    public static final class Companion {
        public final KSerializer<TextRangeSelector> serializer() {
            return C0ETI.LIZ;
        }
    }

    public TextRangeSelector(int i, AnimatedNumber animatedNumber, TextShape textShape, AnimatedNumber animatedNumber2, TextRangeUnits textRangeUnits, AnimatedNumber animatedNumber3, AnimatedNumber animatedNumber4) {
        if (2 != (i & 2)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2, C0ETI.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = animatedNumber;
        }
        this.LIZIZ = textShape.LIZ;
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = animatedNumber2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = textRangeUnits;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = animatedNumber3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = animatedNumber4;
        }
    }
}
