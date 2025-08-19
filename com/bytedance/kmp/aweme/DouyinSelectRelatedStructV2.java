package com.bytedance.kmp.aweme;

import X.C0EE6;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class DouyinSelectRelatedStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<DouyinSelectRelatedStructV2> serializer() {
            return C0EE6.LIZ;
        }
    }

    public DouyinSelectRelatedStructV2() {
        this.LIZ = null;
    }

    public DouyinSelectRelatedStructV2(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EE6.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
