package com.bytedance.kmp.aweme;

import X.C366890EJw;
import X.C366900EJx;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EntVIPDataStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C366900EJx.LIZ), null};
    public final List<EntVIPConfigV2> LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<EntVIPDataStructV2> serializer() {
            return C366890EJw.LIZ;
        }
    }

    public EntVIPDataStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public EntVIPDataStructV2(int i, Integer num, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366890EJw.LIZIZ);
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
