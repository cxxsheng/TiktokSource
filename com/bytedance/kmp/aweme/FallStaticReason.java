package com.bytedance.kmp.aweme;

import X.C0EFH;
import X.C0EFI;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FallStaticReason {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C0EFI.LIZ)};
    public final List<FallReasonContainer> LIZ;

    public static final class Companion {
        public final KSerializer<FallStaticReason> serializer() {
            return C0EFH.LIZ;
        }
    }

    public FallStaticReason() {
        this.LIZ = null;
    }

    public FallStaticReason(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EFH.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
