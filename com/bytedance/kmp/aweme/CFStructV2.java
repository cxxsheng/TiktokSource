package com.bytedance.kmp.aweme;

import X.C365130EDc;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CFStructV2 {
    public static final Companion Companion = new Companion();
    public final AwemeStructV2 LIZ;

    public static final class Companion {
        public final KSerializer<CFStructV2> serializer() {
            return C365130EDc.LIZ;
        }
    }

    public CFStructV2() {
        this.LIZ = null;
    }

    public CFStructV2(int i, AwemeStructV2 awemeStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365130EDc.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = awemeStructV2;
        }
    }
}
