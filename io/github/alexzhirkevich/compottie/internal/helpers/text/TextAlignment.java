package io.github.alexzhirkevich.compottie.internal.helpers.text;

import X.C369620EUj;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TextAlignment {
    public static final Companion Companion = new Companion();
    public final AnimatedVector2 LIZ;
    public final TextGrouping LIZIZ;

    public static final class Companion {
        public final KSerializer<TextAlignment> serializer() {
            return C369620EUj.LIZ;
        }
    }

    public TextAlignment(AnimatedVector2 animatedVector2, TextGrouping textGrouping) {
        this.LIZ = animatedVector2;
        this.LIZIZ = textGrouping;
    }

    public TextAlignment(int i, AnimatedVector2 animatedVector2, TextGrouping textGrouping) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C369620EUj.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = animatedVector2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = textGrouping;
        }
    }
}
