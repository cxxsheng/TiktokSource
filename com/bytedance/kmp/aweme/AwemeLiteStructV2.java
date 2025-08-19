package com.bytedance.kmp.aweme;

import X.C960360azP;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class AwemeLiteStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final AwemeLiteButtonStructV2 LJI;
    public final Boolean LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Boolean LJIIJ;
    public final Boolean LJIIJJI;
    public final AwemeLiteButtonStructV2 LJIIL;
    public final AwemeLiteInteractionStructV2 LJIILIIL;
    public final Integer LJIILJJIL;
    public final AwemeLiteFeedFissionStructV2 LJIILL;
    public final Boolean LJIILLIIL;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<AwemeLiteStructV2> serializer() {
            return C960360azP.LIZ;
        }
    }

    public AwemeLiteStructV2() {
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

    public AwemeLiteStructV2(int i, Integer num, Boolean bool, Boolean bool2, Boolean bool3, String str, Integer num2, AwemeLiteButtonStructV2 awemeLiteButtonStructV2, Boolean bool4, String str2, String str3, Boolean bool5, Boolean bool6, AwemeLiteButtonStructV2 awemeLiteButtonStructV22, AwemeLiteInteractionStructV2 awemeLiteInteractionStructV2, Integer num3, AwemeLiteFeedFissionStructV2 awemeLiteFeedFissionStructV2, Boolean bool7) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C960360azP.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = awemeLiteButtonStructV2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = bool4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str3;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = bool5;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = bool6;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = awemeLiteButtonStructV22;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = awemeLiteInteractionStructV2;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = num3;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = awemeLiteFeedFissionStructV2;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = bool7;
        }
    }
}
