package com.bytedance.kmp.aweme;

import X.C0EFW;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CommerceLifeOption {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;

    public static final class Companion {
        public final KSerializer<CommerceLifeOption> serializer() {
            return C0EFW.LIZ;
        }
    }

    public CommerceLifeOption() {
        this.LIZ = null;
    }

    public CommerceLifeOption(int i, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EFW.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
    }
}
