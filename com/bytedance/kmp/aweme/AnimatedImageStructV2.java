package com.bytedance.kmp.aweme;

import X.C0ED4;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnimatedImageStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<AnimatedImageStructV2> serializer() {
            return C0ED4.LIZ;
        }
    }

    public AnimatedImageStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public AnimatedImageStructV2(int i, Integer num, Integer num2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ED4.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
    }
}
