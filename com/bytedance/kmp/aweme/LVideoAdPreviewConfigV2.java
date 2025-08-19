package com.bytedance.kmp.aweme;

import X.C0EEZ;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LVideoAdPreviewConfigV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Long LIZIZ;

    public static final class Companion {
        public final KSerializer<LVideoAdPreviewConfigV2> serializer() {
            return C0EEZ.LIZ;
        }
    }

    public LVideoAdPreviewConfigV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LVideoAdPreviewConfigV2(int i, Boolean bool, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEZ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
    }
}
