package com.bytedance.kmp.aweme;

import X.C368710EQw;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesInteractiveV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final InteractiveConfigV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<SeriesInteractiveV2> serializer() {
            return C368710EQw.LIZ;
        }
    }

    public SeriesInteractiveV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public SeriesInteractiveV2(int i, Boolean bool, InteractiveConfigV2 interactiveConfigV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368710EQw.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = interactiveConfigV2;
        }
    }
}
