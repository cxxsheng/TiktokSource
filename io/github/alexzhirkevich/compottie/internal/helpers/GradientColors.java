package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C0ESB;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedGradient;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GradientColors {
    public static final Companion Companion = new Companion();
    public final AnimatedGradient LIZ;
    public final int LIZIZ;

    public static final class Companion {
        public final KSerializer<GradientColors> serializer() {
            return C0ESB.LIZ;
        }
    }

    public GradientColors(AnimatedGradient colors, int i) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.LIZ = colors;
        this.LIZIZ = i;
    }

    public GradientColors(int i, AnimatedGradient animatedGradient, int i2) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, C0ESB.LIZIZ);
        }
        this.LIZ = animatedGradient;
        if ((i & 2) == 0) {
            this.LIZIZ = 0;
        } else {
            this.LIZIZ = i2;
        }
    }
}
