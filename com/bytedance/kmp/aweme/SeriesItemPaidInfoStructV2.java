package com.bytedance.kmp.aweme;

import X.C0EBD;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesItemPaidInfoStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Long LIZIZ;
    public final SeriesItemLimitFreeV2 LIZJ;

    public static final class Companion {
        public final KSerializer<SeriesItemPaidInfoStructV2> serializer() {
            return C0EBD.LIZ;
        }
    }

    public SeriesItemPaidInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public SeriesItemPaidInfoStructV2(int i, Integer num, Long l, SeriesItemLimitFreeV2 seriesItemLimitFreeV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EBD.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = seriesItemLimitFreeV2;
        }
    }
}
