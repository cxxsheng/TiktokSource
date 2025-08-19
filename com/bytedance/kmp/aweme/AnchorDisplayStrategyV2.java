package com.bytedance.kmp.aweme;

import X.C366010EGm;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnchorDisplayStrategyV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;

    public static final class Companion {
        public final KSerializer<AnchorDisplayStrategyV2> serializer() {
            return C366010EGm.LIZ;
        }
    }

    public AnchorDisplayStrategyV2() {
        this.LIZ = null;
    }

    public AnchorDisplayStrategyV2(int i, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366010EGm.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
    }
}
