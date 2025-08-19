package com.bytedance.kmp.aweme;

import X.C0ECC;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ItemEntVIPConfigV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Boolean LIZIZ;

    public static final class Companion {
        public final KSerializer<ItemEntVIPConfigV2> serializer() {
            return C0ECC.LIZ;
        }
    }

    public ItemEntVIPConfigV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ItemEntVIPConfigV2(int i, Boolean bool, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ECC.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
    }
}
