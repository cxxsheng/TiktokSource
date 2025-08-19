package com.bytedance.kmp.aweme;

import X.C367080EKp;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ClueButton {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Long LIZIZ;

    public static final class Companion {
        public final KSerializer<ClueButton> serializer() {
            return C367080EKp.LIZ;
        }
    }

    public ClueButton() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ClueButton(int i, Integer num, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367080EKp.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
    }
}
