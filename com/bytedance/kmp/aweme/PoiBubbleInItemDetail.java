package com.bytedance.kmp.aweme;

import X.C365660EFd;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiBubbleInItemDetail {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<PoiBubbleInItemDetail> serializer() {
            return C365660EFd.LIZ;
        }
    }

    public PoiBubbleInItemDetail() {
        this.LIZ = null;
    }

    public PoiBubbleInItemDetail(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365660EFd.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
