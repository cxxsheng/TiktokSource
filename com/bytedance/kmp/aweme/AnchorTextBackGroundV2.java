package com.bytedance.kmp.aweme;

import X.C366620EIv;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnchorTextBackGroundV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<AnchorTextBackGroundV2> serializer() {
            return C366620EIv.LIZ;
        }
    }

    public AnchorTextBackGroundV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public AnchorTextBackGroundV2(int i, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366620EIv.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
    }
}
