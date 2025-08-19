package com.bytedance.kmp.aweme;

import X.C0EGR;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class HighlightPosition {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<HighlightPosition> serializer() {
            return C0EGR.LIZ;
        }
    }

    public HighlightPosition() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public HighlightPosition(int i, Integer num, Integer num2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EGR.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
    }
}
