package com.bytedance.kmp.aweme;

import X.C0EBI;
import X.C0EBJ;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EntertainmentVideoPaidWayV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {new ArrayListSerializer(C0EBJ.LIZ), null, null};
    public final List<EntertainmentPaidWayInfoV2> LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;

    public static final class Companion {
        public final KSerializer<EntertainmentVideoPaidWayV2> serializer() {
            return C0EBI.LIZ;
        }
    }

    public EntertainmentVideoPaidWayV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public EntertainmentVideoPaidWayV2(int i, List list, Integer num, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EBI.LIZIZ);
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
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
    }
}
