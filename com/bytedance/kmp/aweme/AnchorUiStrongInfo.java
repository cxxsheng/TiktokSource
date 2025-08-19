package com.bytedance.kmp.aweme;

import X.C0EM0;
import X.C0EM1;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnchorUiStrongInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {null, new ArrayListSerializer(C0EM1.LIZ)};
    public final RawMapStruct LIZ;
    public final List<AnchorUiComponents> LIZIZ;

    public static final class Companion {
        public final KSerializer<AnchorUiStrongInfo> serializer() {
            return C0EM0.LIZ;
        }
    }

    public AnchorUiStrongInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public AnchorUiStrongInfo(int i, RawMapStruct rawMapStruct, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EM0.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = rawMapStruct;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
    }
}
