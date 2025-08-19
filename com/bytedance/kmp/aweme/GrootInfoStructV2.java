package com.bytedance.kmp.aweme;

import X.C368750ERa;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GrootInfoStructV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final String LIZIZ;
    public final Float LIZJ;

    public static final class Companion {
        public final KSerializer<GrootInfoStructV2> serializer() {
            return C368750ERa.LIZ;
        }
    }

    public GrootInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public GrootInfoStructV2(int i, Long l, String str, Float f) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368750ERa.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = f;
        }
    }
}
