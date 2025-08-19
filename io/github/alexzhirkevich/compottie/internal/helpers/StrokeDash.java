package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C369290ETc;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class StrokeDash {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final AnimatedNumber LIZLLL;

    public static final class Companion {
        public final KSerializer<StrokeDash> serializer() {
            return C369290ETc.LIZ;
        }
    }

    public StrokeDash(String str, String str2, String dashType, AnimatedNumber value) {
        Intrinsics.checkNotNullParameter(dashType, "dashType");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = dashType;
        this.LIZLLL = value;
    }

    public StrokeDash(int i, String str, String str2, String str3, AnimatedNumber animatedNumber) {
        if (12 != (i & 12)) {
            PluginExceptionsKt.throwMissingFieldException(i, 12, C369290ETc.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        this.LIZJ = str3;
        this.LIZLLL = animatedNumber;
    }
}
