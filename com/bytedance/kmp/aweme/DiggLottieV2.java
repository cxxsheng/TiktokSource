package com.bytedance.kmp.aweme;

import X.C364880ECd;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class DiggLottieV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<DiggLottieV2> serializer() {
            return C364880ECd.LIZ;
        }
    }

    public DiggLottieV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public DiggLottieV2(int i, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364880ECd.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
