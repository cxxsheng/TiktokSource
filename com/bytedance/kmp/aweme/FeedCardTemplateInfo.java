package com.bytedance.kmp.aweme;

import X.C0EO4;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FeedCardTemplateInfo {
    public static final Companion Companion = new Companion();
    public final FeedCardBackgroundInfo LIZ;
    public final FeedCardActionButtonInfo LIZIZ;
    public final FeedCardDislikeButtonInfo LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final FeedCardEventTrackInfo LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final String LJIIJ;
    public final Integer LJIIJJI;
    public final FeedCardNativeConfig LJIIL;
    public final FeedCardLynxConfig LJIILIIL;
    public final Boolean LJIILJJIL;
    public final Boolean LJIILL;
    public final FeedCardGaiYaInfo LJIILLIIL;
    public final FeedCardSubscribeConfig LJIIZILJ;
    public final Boolean LJIJ;
    public final String LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;

    public static final class Companion {
        public final KSerializer<FeedCardTemplateInfo> serializer() {
            return C0EO4.LIZ;
        }
    }

    public FeedCardTemplateInfo() {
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
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIJJ = null;
        this.LJIJJLI = null;
    }

    public FeedCardTemplateInfo(int i, FeedCardBackgroundInfo feedCardBackgroundInfo, FeedCardActionButtonInfo feedCardActionButtonInfo, FeedCardDislikeButtonInfo feedCardDislikeButtonInfo, Integer num, String str, String str2, String str3, String str4, FeedCardEventTrackInfo feedCardEventTrackInfo, Boolean bool, String str5, Integer num2, FeedCardNativeConfig feedCardNativeConfig, FeedCardLynxConfig feedCardLynxConfig, Boolean bool2, Boolean bool3, FeedCardGaiYaInfo feedCardGaiYaInfo, FeedCardSubscribeConfig feedCardSubscribeConfig, Boolean bool4, String str6, String str7, String str8) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EO4.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = feedCardBackgroundInfo;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = feedCardActionButtonInfo;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = feedCardDislikeButtonInfo;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = feedCardEventTrackInfo;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = bool;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str5;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = num2;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = feedCardNativeConfig;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = feedCardLynxConfig;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = bool2;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = bool3;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = feedCardGaiYaInfo;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = feedCardSubscribeConfig;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = bool4;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = str6;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = str7;
        }
        if ((i & 2097152) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str8;
        }
    }
}
