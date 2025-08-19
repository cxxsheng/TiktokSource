package com.bytedance.kmp.aweme;

import X.C0EDP;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesMaterialInfoV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;

    public static final class Companion {
        public final KSerializer<SeriesMaterialInfoV2> serializer() {
            return C0EDP.LIZ;
        }
    }

    public SeriesMaterialInfoV2() {
        this.LIZ = null;
    }

    public SeriesMaterialInfoV2(int i, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EDP.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
    }
}
