package com.bytedance.kmp.shopping.live.model;

import X.C367870ENq;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ECV2AuctionIncrPrice {
    public static final Companion Companion = new Companion();
    public final long LIZ;
    public final long LIZIZ;

    public static final class Companion {
        public final KSerializer<ECV2AuctionIncrPrice> serializer() {
            return C367870ENq.LIZ;
        }
    }

    public ECV2AuctionIncrPrice() {
    }

    public ECV2AuctionIncrPrice(int i, long j, long j2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367870ENq.LIZIZ);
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
    }
}
