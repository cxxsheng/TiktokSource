package com.bytedance.kmp.aweme;

import X.C0EI9;
import X.C366400EHz;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LifeVideoRestrictStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C0EI9.LIZ)};
    public final List<LifeVideoRestrictDetail> LIZ;

    public static final class Companion {
        public final KSerializer<LifeVideoRestrictStruct> serializer() {
            return C366400EHz.LIZ;
        }
    }

    public LifeVideoRestrictStruct() {
        this.LIZ = null;
    }

    public LifeVideoRestrictStruct(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366400EHz.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
