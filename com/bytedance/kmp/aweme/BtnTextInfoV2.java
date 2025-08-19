package com.bytedance.kmp.aweme;

import X.C365650EFc;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class BtnTextInfoV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<BtnTextInfoV2> serializer() {
            return C365650EFc.LIZ;
        }
    }

    public BtnTextInfoV2() {
        this.LIZ = null;
    }

    public BtnTextInfoV2(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365650EFc.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
