package com.bytedance.kmp.aweme;

import X.C0ELM;
import X.C367380ELt;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LVideoEntranceDataV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ;
    public final List<LVideoEntranceV2> LIZ;
    public final List<LVideoEntranceV2> LIZIZ;

    public static final class Companion {
        public final KSerializer<LVideoEntranceDataV2> serializer() {
            return C367380ELt.LIZ;
        }
    }

    public LVideoEntranceDataV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    static {
        C0ELM c0elm = C0ELM.LIZ;
        LIZJ = new KSerializer[]{new ArrayListSerializer(c0elm), new ArrayListSerializer(c0elm)};
    }

    public LVideoEntranceDataV2(int i, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367380ELt.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list2;
        }
    }
}
