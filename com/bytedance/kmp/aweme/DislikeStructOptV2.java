package com.bytedance.kmp.aweme;

import X.C0EAW;
import X.C364830EBy;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class DislikeStructOptV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, null, new ArrayListSerializer(C0EAW.LIZ)};
    public final String LIZ;
    public final String LIZIZ;
    public final List<DislikeEntityStructOptV2> LIZJ;

    public static final class Companion {
        public final KSerializer<DislikeStructOptV2> serializer() {
            return C364830EBy.LIZ;
        }
    }

    public DislikeStructOptV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public DislikeStructOptV2(int i, String str, String str2, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364830EBy.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
    }
}
