package com.bytedance.kmp.aweme;

import X.C366040EGp;
import X.C366060EGr;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiFullReductionStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C366040EGp.LIZ)};
    public final List<PoiFullReduceStruct> LIZ;

    public static final class Companion {
        public final KSerializer<PoiFullReductionStruct> serializer() {
            return C366060EGr.LIZ;
        }
    }

    public PoiFullReductionStruct() {
        this.LIZ = null;
    }

    public PoiFullReductionStruct(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366060EGr.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
