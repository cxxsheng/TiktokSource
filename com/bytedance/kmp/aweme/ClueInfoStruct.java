package com.bytedance.kmp.aweme;

import X.C367070EKo;
import X.C367080EKp;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ClueInfoStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, null, new ArrayListSerializer(C367080EKp.LIZ)};
    public final Boolean LIZ;
    public final String LIZIZ;
    public final List<ClueButton> LIZJ;

    public static final class Companion {
        public final KSerializer<ClueInfoStruct> serializer() {
            return C367070EKo.LIZ;
        }
    }

    public ClueInfoStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public ClueInfoStruct(int i, Boolean bool, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367070EKo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
    }
}
