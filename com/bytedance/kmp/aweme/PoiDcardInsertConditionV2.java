package com.bytedance.kmp.aweme;

import X.C0EHC;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiDcardInsertConditionV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<PoiDcardInsertConditionV2> serializer() {
            return C0EHC.LIZ;
        }
    }

    public PoiDcardInsertConditionV2() {
        this.LIZ = null;
    }

    public PoiDcardInsertConditionV2(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EHC.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
