package com.bytedance.kmp.shopping.live.model;

import X.C0EOZ;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class KMPLivePopMessage {
    public static final Companion Companion = new Companion();
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final ECV2DelayParam LIZLLL;
    public final ECV2PopMsgProductInfo LJ;

    public static final class Companion {
        public final KSerializer<KMPLivePopMessage> serializer() {
            return C0EOZ.LIZ;
        }
    }

    public KMPLivePopMessage() {
    }

    public KMPLivePopMessage(int i, int i2, int i3, long j, ECV2DelayParam eCV2DelayParam, ECV2PopMsgProductInfo eCV2PopMsgProductInfo) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EOZ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0;
        } else {
            this.LIZ = i2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = 0;
        } else {
            this.LIZIZ = i3;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0L;
        } else {
            this.LIZJ = j;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = eCV2DelayParam;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = eCV2PopMsgProductInfo;
        }
    }
}
