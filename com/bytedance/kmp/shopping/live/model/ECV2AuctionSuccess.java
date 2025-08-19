package com.bytedance.kmp.shopping.live.model;

import X.C368000EOd;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ECV2AuctionSuccess {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final long LJIIJJI;
    public final long LJIIL;
    public final String LJIILIIL;

    public static final class Companion {
        public final KSerializer<ECV2AuctionSuccess> serializer() {
            return C368000EOd.LIZ;
        }
    }

    public ECV2AuctionSuccess() {
    }

    public ECV2AuctionSuccess(int i, String str, long j, String str2, String str3, long j2, long j3, long j4, long j5, String str4, String str5, String str6, long j6, long j7, String str7) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368000EOd.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = 0L;
        } else {
            this.LIZIZ = j;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = 0L;
        } else {
            this.LJ = j2;
        }
        if ((i & 32) == 0) {
            this.LJFF = 0L;
        } else {
            this.LJFF = j3;
        }
        if ((i & 64) == 0) {
            this.LJI = 0L;
        } else {
            this.LJI = j4;
        }
        if ((i & 128) == 0) {
            this.LJII = 0L;
        } else {
            this.LJII = j5;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str5;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str6;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = 0L;
        } else {
            this.LJIIJJI = j6;
        }
        this.LJIIL = (i & 4096) != 0 ? j7 : 0L;
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str7;
        }
    }
}
