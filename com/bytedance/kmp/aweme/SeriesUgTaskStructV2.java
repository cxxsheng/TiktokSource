package com.bytedance.kmp.aweme;

import X.C365330EDw;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesUgTaskStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<SeriesUgTaskStructV2> serializer() {
            return C365330EDw.LIZ;
        }
    }

    public SeriesUgTaskStructV2() {
        this.LIZ = null;
    }

    public SeriesUgTaskStructV2(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365330EDw.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
