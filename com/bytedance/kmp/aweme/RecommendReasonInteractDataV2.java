package com.bytedance.kmp.aweme;

import X.C0EEV;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RecommendReasonInteractDataV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;

    public static final class Companion {
        public final KSerializer<RecommendReasonInteractDataV2> serializer() {
            return C0EEV.LIZ;
        }
    }

    public RecommendReasonInteractDataV2() {
        this.LIZ = null;
    }

    public RecommendReasonInteractDataV2(int i, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEV.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
    }
}
