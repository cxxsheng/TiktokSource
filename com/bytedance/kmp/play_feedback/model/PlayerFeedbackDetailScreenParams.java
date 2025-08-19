package com.bytedance.kmp.play_feedback.model;

import X.C369160ESp;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PlayerFeedbackDetailScreenParams {
    public static final Companion Companion = new Companion();
    public static final int LIZJ = 8;
    public IssueGroup LIZ;
    public final byte[] LIZIZ;

    public static final class Companion {
        public final KSerializer<PlayerFeedbackDetailScreenParams> serializer() {
            return C369160ESp.LIZ;
        }
    }

    public PlayerFeedbackDetailScreenParams() {
    }

    public PlayerFeedbackDetailScreenParams(int i, IssueGroup issueGroup, byte[] bArr) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C369160ESp.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = issueGroup;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bArr;
        }
    }
}
