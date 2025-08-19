package com.bytedance.kmp.aweme;

import X.C0EFG;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FallReasonCandidate {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Long LIZIZ;
    public final FallStaticReason LIZJ;

    public static final class Companion {
        public final KSerializer<FallReasonCandidate> serializer() {
            return C0EFG.LIZ;
        }
    }

    public FallReasonCandidate() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public FallReasonCandidate(int i, Long l, Long l2, FallStaticReason fallStaticReason) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EFG.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = fallStaticReason;
        }
    }
}
