package com.bytedance.kmp.aweme;

import X.C364470EAo;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AncestorInfoStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;

    public static final class Companion {
        public final KSerializer<AncestorInfoStructV2> serializer() {
            return C364470EAo.LIZ;
        }
    }

    public AncestorInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public AncestorInfoStructV2(int i, Integer num, Long l, Long l2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364470EAo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l2;
        }
    }
}
