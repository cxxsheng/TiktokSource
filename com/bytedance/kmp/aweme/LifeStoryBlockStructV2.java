package com.bytedance.kmp.aweme;

import X.C367360ELr;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LifeStoryBlockStructV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Boolean LIZIZ;

    public static final class Companion {
        public final KSerializer<LifeStoryBlockStructV2> serializer() {
            return C367360ELr.LIZ;
        }
    }

    public LifeStoryBlockStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LifeStoryBlockStructV2(int i, Boolean bool, Boolean bool2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367360ELr.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool2;
        }
    }
}
