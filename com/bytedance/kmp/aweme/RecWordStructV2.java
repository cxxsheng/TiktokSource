package com.bytedance.kmp.aweme;

import X.C0E9K;
import X.C0ECQ;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RecWordStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C0E9K.LIZ), null};
    public final List<RecWordV2> LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<RecWordStructV2> serializer() {
            return C0ECQ.LIZ;
        }
    }

    public RecWordStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public RecWordStructV2(int i, Integer num, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ECQ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
