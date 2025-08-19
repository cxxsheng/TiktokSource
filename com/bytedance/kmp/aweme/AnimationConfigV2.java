package com.bytedance.kmp.aweme;

import X.C365510EEo;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnimationConfigV2 {
    public static final Companion Companion = new Companion();
    public final int[] LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<AnimationConfigV2> serializer() {
            return C365510EEo.LIZ;
        }
    }

    public AnimationConfigV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public AnimationConfigV2(int i, Integer num, int[] iArr) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365510EEo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = iArr;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
