package com.bytedance.kmp.shopping.live.model;

import X.C368420EPt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class KMPProductRefreshMessage {
    public static final Companion Companion = new Companion();
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final RequestInfo LJ;
    public final ProductInfo LJFF;
    public final ECHotAtmosphere LJI;
    public final AuctionInfo LJII;
    public final AuctionAtmosphere LJIIIIZZ;
    public final long LJIIIZ;

    public static final class Companion {
        public final KSerializer<KMPProductRefreshMessage> serializer() {
            return C368420EPt.LIZ;
        }
    }

    public KMPProductRefreshMessage() {
    }

    public KMPProductRefreshMessage(int i, long j, long j2, long j3, int i2, RequestInfo requestInfo, ProductInfo productInfo, ECHotAtmosphere eCHotAtmosphere, AuctionInfo auctionInfo, AuctionAtmosphere auctionAtmosphere, long j4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368420EPt.LIZIZ);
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
        if ((i & 8) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = requestInfo;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = productInfo;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = eCHotAtmosphere;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = auctionInfo;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = auctionAtmosphere;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = 0L;
        } else {
            this.LJIIIZ = j4;
        }
    }
}
