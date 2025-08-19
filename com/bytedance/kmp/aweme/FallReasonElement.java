package com.bytedance.kmp.aweme;

import X.C0EFJ;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FallReasonElement {
    public static final Companion Companion = new Companion();
    public final ReasonTextInfo LIZ;
    public final ReasonImageInfo LIZIZ;

    public static final class Companion {
        public final KSerializer<FallReasonElement> serializer() {
            return C0EFJ.LIZ;
        }
    }

    public FallReasonElement() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public FallReasonElement(int i, ReasonTextInfo reasonTextInfo, ReasonImageInfo reasonImageInfo) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EFJ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = reasonTextInfo;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = reasonImageInfo;
        }
    }
}
