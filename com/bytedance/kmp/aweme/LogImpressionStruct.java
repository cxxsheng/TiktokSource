package com.bytedance.kmp.aweme;

import X.C366500EIj;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LogImpressionStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<LogImpressionStruct> serializer() {
            return C366500EIj.LIZ;
        }
    }

    public LogImpressionStruct() {
        this.LIZ = null;
    }

    public LogImpressionStruct(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366500EIj.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
