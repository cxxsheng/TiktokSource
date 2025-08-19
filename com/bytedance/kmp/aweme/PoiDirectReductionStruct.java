package com.bytedance.kmp.aweme;

import X.C366030EGo;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiDirectReductionStruct {
    public static final Companion Companion = new Companion();
    public final Long LIZ;

    public static final class Companion {
        public final KSerializer<PoiDirectReductionStruct> serializer() {
            return C366030EGo.LIZ;
        }
    }

    public PoiDirectReductionStruct() {
        this.LIZ = null;
    }

    public PoiDirectReductionStruct(int i, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366030EGo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
    }
}
