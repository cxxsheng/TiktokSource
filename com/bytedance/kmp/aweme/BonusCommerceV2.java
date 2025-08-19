package com.bytedance.kmp.aweme;

import X.C365630EFa;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class BonusCommerceV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;

    public static final class Companion {
        public final KSerializer<BonusCommerceV2> serializer() {
            return C365630EFa.LIZ;
        }
    }

    public BonusCommerceV2() {
        this.LIZ = null;
    }

    public BonusCommerceV2(int i, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365630EFa.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
    }
}
