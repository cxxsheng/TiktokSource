package com.bytedance.kmp.aweme;

import X.C366530EIm;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiTagRateCardExpGroupStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<PoiTagRateCardExpGroupStruct> serializer() {
            return C366530EIm.LIZ;
        }
    }

    public PoiTagRateCardExpGroupStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public PoiTagRateCardExpGroupStruct(int i, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366530EIm.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
