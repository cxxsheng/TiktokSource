package com.bytedance.kmp.aweme;

import X.C0EF0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveFeedbackCondition {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Long LIZIZ;
    public final long[] LIZJ;
    public final Long LIZLLL;
    public final Long LJ;

    public static final class Companion {
        public final KSerializer<LiveFeedbackCondition> serializer() {
            return C0EF0.LIZ;
        }
    }

    public LiveFeedbackCondition() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public LiveFeedbackCondition(int i, Long l, Long l2, long[] jArr, Long l3, Long l4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EF0.LIZIZ);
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
            this.LIZJ = jArr;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l4;
        }
    }
}
