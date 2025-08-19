package com.bytedance.kmp.aweme;

import X.C0EIW;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class BubbleConfig {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;

    public static final class Companion {
        public final KSerializer<BubbleConfig> serializer() {
            return C0EIW.LIZ;
        }
    }

    public BubbleConfig() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public BubbleConfig(int i, Long l, Long l2, Long l3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EIW.LIZIZ);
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
            this.LIZJ = l3;
        }
    }
}
