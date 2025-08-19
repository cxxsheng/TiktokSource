package com.bytedance.kmp.play_feedback.model;

import X.C0EQR;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FeedbackResp {
    public static final Companion Companion = new Companion();
    public final int LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<FeedbackResp> serializer() {
            return C0EQR.LIZ;
        }
    }

    public FeedbackResp() {
        this.LIZIZ = "";
    }

    public FeedbackResp(int i, int i2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQR.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0;
        } else {
            this.LIZ = i2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = "";
        } else {
            this.LIZIZ = str;
        }
    }
}
