package com.bytedance.kmp.aweme;

import X.C365280EDr;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class InteractSubBarContentV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<InteractSubBarContentV2> serializer() {
            return C365280EDr.LIZ;
        }
    }

    public InteractSubBarContentV2() {
        this.LIZ = null;
    }

    public InteractSubBarContentV2(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365280EDr.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
