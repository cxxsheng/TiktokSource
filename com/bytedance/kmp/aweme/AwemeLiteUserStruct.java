package com.bytedance.kmp.aweme;

import X.C0EN8;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeLiteUserStruct {
    public static final Companion Companion = new Companion();
    public final CreationTaskGuideInfo LIZ;

    public static final class Companion {
        public final KSerializer<AwemeLiteUserStruct> serializer() {
            return C0EN8.LIZ;
        }
    }

    public AwemeLiteUserStruct() {
        this.LIZ = null;
    }

    public AwemeLiteUserStruct(int i, CreationTaskGuideInfo creationTaskGuideInfo) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EN8.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = creationTaskGuideInfo;
        }
    }
}
