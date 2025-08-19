package com.bytedance.kmp.aweme;

import X.C0EE9;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TcrMatchSeriesInfoV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;

    public static final class Companion {
        public final KSerializer<TcrMatchSeriesInfoV2> serializer() {
            return C0EE9.LIZ;
        }
    }

    public TcrMatchSeriesInfoV2() {
        this.LIZ = null;
    }

    public TcrMatchSeriesInfoV2(int i, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EE9.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
    }
}
