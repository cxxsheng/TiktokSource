package com.bytedance.kmp.aweme;

import X.C365180EDh;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class UserProfileStructV2 {
    public static final Companion Companion = new Companion();
    public final Double LIZ;

    public static final class Companion {
        public final KSerializer<UserProfileStructV2> serializer() {
            return C365180EDh.LIZ;
        }
    }

    public UserProfileStructV2() {
        this.LIZ = null;
    }

    public UserProfileStructV2(int i, Double d) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365180EDh.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = d;
        }
    }
}
