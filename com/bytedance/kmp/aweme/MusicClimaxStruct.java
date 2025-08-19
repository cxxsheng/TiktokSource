package com.bytedance.kmp.aweme;

import X.C0EHQ;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MusicClimaxStruct {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;

    public static final class Companion {
        public final KSerializer<MusicClimaxStruct> serializer() {
            return C0EHQ.LIZ;
        }
    }

    public MusicClimaxStruct() {
        this.LIZ = null;
    }

    public MusicClimaxStruct(int i, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EHQ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
    }
}
