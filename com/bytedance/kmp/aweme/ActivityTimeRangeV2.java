package com.bytedance.kmp.aweme;

import X.C0ECH;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ActivityTimeRangeV2 {
    public static final Companion Companion = new Companion();
    public final Double LIZ;
    public final Double LIZIZ;
    public final Double LIZJ;

    public static final class Companion {
        public final KSerializer<ActivityTimeRangeV2> serializer() {
            return C0ECH.LIZ;
        }
    }

    public ActivityTimeRangeV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public ActivityTimeRangeV2(int i, Double d, Double d2, Double d3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ECH.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = d;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = d2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = d3;
        }
    }
}
