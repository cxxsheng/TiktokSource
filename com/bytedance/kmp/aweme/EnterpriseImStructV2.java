package com.bytedance.kmp.aweme;

import X.C0ED5;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EnterpriseImStructV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<EnterpriseImStructV2> serializer() {
            return C0ED5.LIZ;
        }
    }

    public EnterpriseImStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public EnterpriseImStructV2(int i, Boolean bool, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ED5.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
    }
}
