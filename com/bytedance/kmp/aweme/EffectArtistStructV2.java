package com.bytedance.kmp.aweme;

import X.C0EFT;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EffectArtistStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;

    public static final class Companion {
        public final KSerializer<EffectArtistStructV2> serializer() {
            return C0EFT.LIZ;
        }
    }

    public EffectArtistStructV2() {
        this.LIZ = null;
    }

    public EffectArtistStructV2(int i, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EFT.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
    }
}
