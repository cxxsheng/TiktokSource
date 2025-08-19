package com.bytedance.kmp.aweme;

import X.C0EAN;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FastReplyDataV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final RelativeUserStructV2 LIZIZ;
    public final FastReplyCommentV2 LIZJ;

    public static final class Companion {
        public final KSerializer<FastReplyDataV2> serializer() {
            return C0EAN.LIZ;
        }
    }

    public FastReplyDataV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public FastReplyDataV2(int i, Integer num, RelativeUserStructV2 relativeUserStructV2, FastReplyCommentV2 fastReplyCommentV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EAN.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = relativeUserStructV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = fastReplyCommentV2;
        }
    }
}
