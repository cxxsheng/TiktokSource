package com.bytedance.kmp.aweme;

import X.C0EI0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiRankEntryStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<PoiRankEntryStruct> serializer() {
            return C0EI0.LIZ;
        }
    }

    public PoiRankEntryStruct() {
        this.LIZ = null;
    }

    public PoiRankEntryStruct(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EI0.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
