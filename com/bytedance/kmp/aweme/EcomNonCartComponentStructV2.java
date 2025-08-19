package com.bytedance.kmp.aweme;

import X.C365240EDn;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EcomNonCartComponentStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<EcomNonCartComponentStructV2> serializer() {
            return C365240EDn.LIZ;
        }
    }

    public EcomNonCartComponentStructV2() {
        this.LIZ = null;
    }

    public EcomNonCartComponentStructV2(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365240EDn.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
