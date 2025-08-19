package com.bytedance.kmp.aweme;

import X.C0EJN;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LimitFreeStructV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Integer LIZLLL;

    public static final class Companion {
        public final KSerializer<LimitFreeStructV2> serializer() {
            return C0EJN.LIZ;
        }
    }

    public LimitFreeStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public LimitFreeStructV2(int i, Boolean bool, Long l, Long l2, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJN.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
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
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num;
        }
    }
}
