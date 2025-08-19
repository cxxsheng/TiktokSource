package com.bytedance.kmp.shopping.live.model;

import X.C367900ENt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ECV2DelayParam {
    public static final Companion Companion = new Companion();
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public static final class Companion {
        public final KSerializer<ECV2DelayParam> serializer() {
            return C367900ENt.LIZ;
        }
    }

    public ECV2DelayParam() {
        this.LIZIZ = -1L;
        this.LIZJ = -1L;
    }

    public ECV2DelayParam(int i, int i2, long j, long j2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367900ENt.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0;
        } else {
            this.LIZ = i2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = -1L;
        } else {
            this.LIZIZ = j;
        }
        if ((i & 4) == 0) {
            this.LIZJ = -1L;
        } else {
            this.LIZJ = j2;
        }
    }
}
