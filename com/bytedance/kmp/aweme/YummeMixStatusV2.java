package com.bytedance.kmp.aweme;

import X.C0EEX;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class YummeMixStatusV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;

    public static final class Companion {
        public final KSerializer<YummeMixStatusV2> serializer() {
            return C0EEX.LIZ;
        }
    }

    public YummeMixStatusV2() {
        this.LIZ = null;
    }

    public YummeMixStatusV2(int i, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEX.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
    }
}
