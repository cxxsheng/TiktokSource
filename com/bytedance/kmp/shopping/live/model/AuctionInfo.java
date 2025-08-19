package com.bytedance.kmp.shopping.live.model;

import X.C368410EPs;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AuctionInfo {
    public static final Companion Companion = new Companion();
    public final long LIZ;
    public final String LIZIZ;
    public final AuctionAtmosphere LIZJ;
    public final long LIZLLL;
    public final AuctionUser LJ;

    public static final class Companion {
        public final KSerializer<AuctionInfo> serializer() {
            return C368410EPs.LIZ;
        }
    }

    public AuctionInfo() {
    }

    public AuctionInfo(int i, long j, String str, AuctionAtmosphere auctionAtmosphere, long j2, AuctionUser auctionUser) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368410EPs.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0L;
        } else {
            this.LIZ = j;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = auctionAtmosphere;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0L;
        } else {
            this.LIZLLL = j2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = auctionUser;
        }
    }
}
