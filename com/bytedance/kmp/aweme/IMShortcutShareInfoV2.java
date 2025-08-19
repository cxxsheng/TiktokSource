package com.bytedance.kmp.aweme;

import X.C0EC1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class IMShortcutShareInfoV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final long[] LIZIZ;

    public static final class Companion {
        public final KSerializer<IMShortcutShareInfoV2> serializer() {
            return C0EC1.LIZ;
        }
    }

    public IMShortcutShareInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public IMShortcutShareInfoV2(int i, Integer num, long[] jArr) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EC1.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = jArr;
        }
    }
}
