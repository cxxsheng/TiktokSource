package com.bytedance.kmp.aweme;

import X.C364680EBj;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class DistributeCircleStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;

    public static final class Companion {
        public final KSerializer<DistributeCircleStructV2> serializer() {
            return C364680EBj.LIZ;
        }
    }

    public DistributeCircleStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public DistributeCircleStructV2(int i, Integer num, Boolean bool, Boolean bool2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364680EBj.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool2;
        }
    }
}
