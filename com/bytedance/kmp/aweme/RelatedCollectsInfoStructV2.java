package com.bytedance.kmp.aweme;

import X.C0ED3;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RelatedCollectsInfoStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final CollectsInfoStructV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<RelatedCollectsInfoStructV2> serializer() {
            return C0ED3.LIZ;
        }
    }

    public RelatedCollectsInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public RelatedCollectsInfoStructV2(int i, Integer num, CollectsInfoStructV2 collectsInfoStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ED3.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = collectsInfoStructV2;
        }
    }
}
