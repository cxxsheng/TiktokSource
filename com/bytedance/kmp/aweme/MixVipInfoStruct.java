package com.bytedance.kmp.aweme;

import X.C366020EGn;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MixVipInfoStruct {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;

    public static final class Companion {
        public final KSerializer<MixVipInfoStruct> serializer() {
            return C366020EGn.LIZ;
        }
    }

    public MixVipInfoStruct() {
        this.LIZ = null;
    }

    public MixVipInfoStruct(int i, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366020EGn.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
    }
}
