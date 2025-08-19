package com.bytedance.kmp.aweme;

import X.C0EHN;
import X.C0EHO;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesBillboardInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C0EHO.LIZ)};
    public final List<SeriesBillboardLabel> LIZ;

    public static final class Companion {
        public final KSerializer<SeriesBillboardInfo> serializer() {
            return C0EHN.LIZ;
        }
    }

    public SeriesBillboardInfo() {
        this.LIZ = null;
    }

    public SeriesBillboardInfo(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EHN.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
