package com.bytedance.kmp.aweme;

import X.C0EC7;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CopyContent {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<CopyContent> serializer() {
            return C0EC7.LIZ;
        }
    }

    public CopyContent() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public CopyContent(int i, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EC7.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
    }
}
