package com.bytedance.kmp.aweme;

import X.C0EE8;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RelatedRecInfoStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<RelatedRecInfoStruct> serializer() {
            return C0EE8.LIZ;
        }
    }

    public RelatedRecInfoStruct() {
        this.LIZ = null;
    }

    public RelatedRecInfoStruct(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EE8.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
