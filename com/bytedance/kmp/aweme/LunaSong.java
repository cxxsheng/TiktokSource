package com.bytedance.kmp.aweme;

import X.C367480EMd;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LunaSong {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;

    public static final class Companion {
        public final KSerializer<LunaSong> serializer() {
            return C367480EMd.LIZ;
        }
    }

    public LunaSong() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public LunaSong(int i, Boolean bool, Long l, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367480EMd.LIZIZ);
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
            this.LIZJ = bool;
        }
    }
}
