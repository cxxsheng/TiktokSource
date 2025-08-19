package com.bytedance.kmp.aweme;

import X.C0EFI;
import X.C0EFJ;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FallReasonContainer {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C0EFJ.LIZ)};
    public final List<FallReasonElement> LIZ;

    public static final class Companion {
        public final KSerializer<FallReasonContainer> serializer() {
            return C0EFI.LIZ;
        }
    }

    public FallReasonContainer() {
        this.LIZ = null;
    }

    public FallReasonContainer(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EFI.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
