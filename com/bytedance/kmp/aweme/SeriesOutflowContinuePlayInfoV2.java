package com.bytedance.kmp.aweme;

import X.C0EEU;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesOutflowContinuePlayInfoV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;

    public static final class Companion {
        public final KSerializer<SeriesOutflowContinuePlayInfoV2> serializer() {
            return C0EEU.LIZ;
        }
    }

    public SeriesOutflowContinuePlayInfoV2() {
        this.LIZ = null;
    }

    public SeriesOutflowContinuePlayInfoV2(int i, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEU.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
    }
}
