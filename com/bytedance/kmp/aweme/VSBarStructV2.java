package com.bytedance.kmp.aweme;

import X.C365350EDy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VSBarStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<VSBarStructV2> serializer() {
            return C365350EDy.LIZ;
        }
    }

    public VSBarStructV2() {
        this.LIZ = null;
    }

    public VSBarStructV2(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365350EDy.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
