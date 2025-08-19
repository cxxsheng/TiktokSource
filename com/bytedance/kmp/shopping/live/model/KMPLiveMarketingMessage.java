package com.bytedance.kmp.shopping.live.model;

import X.C367990EOc;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class KMPLiveMarketingMessage {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, null, new ArrayListSerializer(LongSerializer.INSTANCE)};
    public final int LIZ;
    public final ECV2AuctionSuccess LIZIZ;
    public final ECV2AuctionInfo LIZJ;
    public final List<Long> LIZLLL;

    public static final class Companion {
        public final KSerializer<KMPLiveMarketingMessage> serializer() {
            return C367990EOc.LIZ;
        }
    }

    public KMPLiveMarketingMessage() {
        this.LIZ = 4;
    }

    public KMPLiveMarketingMessage(int i, int i2, ECV2AuctionSuccess eCV2AuctionSuccess, ECV2AuctionInfo eCV2AuctionInfo, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367990EOc.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? 4 : i2;
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = eCV2AuctionSuccess;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = eCV2AuctionInfo;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
    }
}
