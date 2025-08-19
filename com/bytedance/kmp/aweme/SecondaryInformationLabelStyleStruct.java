package com.bytedance.kmp.aweme;

import X.C366070EGs;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SecondaryInformationLabelStyleStruct {
    public static final Companion Companion = new Companion();
    public final Long LIZ;

    public static final class Companion {
        public final KSerializer<SecondaryInformationLabelStyleStruct> serializer() {
            return C366070EGs.LIZ;
        }
    }

    public SecondaryInformationLabelStyleStruct() {
        this.LIZ = null;
    }

    public SecondaryInformationLabelStyleStruct(int i, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366070EGs.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
    }
}
