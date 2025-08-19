package com.bytedance.kmp.aweme;

import X.C366360EHv;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TalentBaseFeeInfoStruct {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<TalentBaseFeeInfoStruct> serializer() {
            return C366360EHv.LIZ;
        }
    }

    public TalentBaseFeeInfoStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public TalentBaseFeeInfoStruct(int i, Long l, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366360EHv.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
    }
}
