package com.bytedance.kmp.aweme;

import X.C0EIH;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class UserCenterAdjustment {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<UserCenterAdjustment> serializer() {
            return C0EIH.LIZ;
        }
    }

    public UserCenterAdjustment() {
        this.LIZ = null;
    }

    public UserCenterAdjustment(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EIH.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
