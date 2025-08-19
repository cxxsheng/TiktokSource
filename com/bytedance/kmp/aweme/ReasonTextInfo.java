package com.bytedance.kmp.aweme;

import X.C0EFK;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ReasonTextInfo {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<ReasonTextInfo> serializer() {
            return C0EFK.LIZ;
        }
    }

    public ReasonTextInfo() {
        this.LIZ = null;
    }

    public ReasonTextInfo(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EFK.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
