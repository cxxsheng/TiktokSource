package com.bytedance.kmp.aweme;

import X.C0EKF;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FeedContinuePlayBlockStrategyV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<FeedContinuePlayBlockStrategyV2> serializer() {
            return C0EKF.LIZ;
        }
    }

    public FeedContinuePlayBlockStrategyV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public FeedContinuePlayBlockStrategyV2(int i, Integer num, Integer num2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EKF.LIZIZ);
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
