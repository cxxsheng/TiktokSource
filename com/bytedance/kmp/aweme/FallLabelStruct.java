package com.bytedance.kmp.aweme;

import X.C0EEN;
import X.C0EFG;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FallLabelStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C0EFG.LIZ)};
    public final List<FallReasonCandidate> LIZ;

    public static final class Companion {
        public final KSerializer<FallLabelStruct> serializer() {
            return C0EEN.LIZ;
        }
    }

    public FallLabelStruct() {
        this.LIZ = null;
    }

    public FallLabelStruct(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEN.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
