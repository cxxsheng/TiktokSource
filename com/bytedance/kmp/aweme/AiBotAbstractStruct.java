package com.bytedance.kmp.aweme;

import X.C365820EFt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AiBotAbstractStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<AiBotAbstractStruct> serializer() {
            return C365820EFt.LIZ;
        }
    }

    public AiBotAbstractStruct() {
        this.LIZ = null;
    }

    public AiBotAbstractStruct(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365820EFt.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
