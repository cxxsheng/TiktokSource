package com.bytedance.kmp.shopping.live.model;

import X.C367970EOa;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ECV2PopMsgProductInfo {
    public static final Companion Companion = new Companion();
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public static final class Companion {
        public final KSerializer<ECV2PopMsgProductInfo> serializer() {
            return C367970EOa.LIZ;
        }
    }

    public ECV2PopMsgProductInfo() {
    }

    public ECV2PopMsgProductInfo(int i, long j, long j2, long j3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367970EOa.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0L;
        } else {
            this.LIZ = j;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = 0L;
        } else {
            this.LIZIZ = j2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0L;
        } else {
            this.LIZJ = j3;
        }
    }
}
