package com.bytedance.kmp.aweme;

import X.C368600EQl;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MktCouponInfo {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final String LJ;
    public final Long LJFF;
    public final Long LJI;
    public final Long LJII;
    public final Long LJIIIIZZ;
    public final Long LJIIIZ;
    public final Boolean LJIIJ;
    public final Boolean LJIIJJI;
    public final RawMapStruct LJIIL;
    public final MarketingDisplayInfo LJIILIIL;
    public final Boolean LJIILJJIL;
    public final Boolean LJIILL;
    public final Long LJIILLIIL;

    public static final class Companion {
        public final KSerializer<MktCouponInfo> serializer() {
            return C368600EQl.LIZ;
        }
    }

    public MktCouponInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
    }

    public MktCouponInfo(int i, String str, Long l, String str2, Long l2, String str3, Long l3, Long l4, Long l5, Long l6, Long l7, Boolean bool, Boolean bool2, RawMapStruct rawMapStruct, MarketingDisplayInfo marketingDisplayInfo, Boolean bool3, Boolean bool4, Long l8) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368600EQl.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = l4;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = l5;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = l6;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = l7;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = bool;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = bool2;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = rawMapStruct;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = marketingDisplayInfo;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = bool3;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = bool4;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = l8;
        }
    }
}
