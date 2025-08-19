package com.bytedance.kmp.aweme;

import X.C0EE3;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ChanFeedExtraStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<ChanFeedExtraStructV2> serializer() {
            return C0EE3.LIZ;
        }
    }

    public ChanFeedExtraStructV2() {
        this.LIZ = null;
    }

    public ChanFeedExtraStructV2(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EE3.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
