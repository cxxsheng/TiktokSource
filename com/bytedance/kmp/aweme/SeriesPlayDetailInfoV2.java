package com.bytedance.kmp.aweme;

import X.C0EC3;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesPlayDetailInfoV2 {
    public static final Companion Companion = new Companion();
    public final SeriesOutflowContinuePlayInfoV2 LIZ;
    public final SeriesItemTitlePrefixV2 LIZIZ;
    public final Long LIZJ;

    public static final class Companion {
        public final KSerializer<SeriesPlayDetailInfoV2> serializer() {
            return C0EC3.LIZ;
        }
    }

    public SeriesPlayDetailInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public SeriesPlayDetailInfoV2(int i, SeriesOutflowContinuePlayInfoV2 seriesOutflowContinuePlayInfoV2, SeriesItemTitlePrefixV2 seriesItemTitlePrefixV2, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EC3.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = seriesOutflowContinuePlayInfoV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = seriesItemTitlePrefixV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l;
        }
    }
}
