package com.bytedance.kmp.aweme;

import X.C365790EFq;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SuctionBottomFrequencyV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<SuctionBottomFrequencyV2> serializer() {
            return C365790EFq.LIZ;
        }
    }

    public SuctionBottomFrequencyV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public SuctionBottomFrequencyV2(int i, Integer num, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365790EFq.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
