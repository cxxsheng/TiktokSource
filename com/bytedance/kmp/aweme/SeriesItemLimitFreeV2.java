package com.bytedance.kmp.aweme;

import X.C0EEQ;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesItemLimitFreeV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Long LIZIZ;

    public static final class Companion {
        public final KSerializer<SeriesItemLimitFreeV2> serializer() {
            return C0EEQ.LIZ;
        }
    }

    public SeriesItemLimitFreeV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public SeriesItemLimitFreeV2(int i, Long l, Long l2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEQ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l2;
        }
    }
}
