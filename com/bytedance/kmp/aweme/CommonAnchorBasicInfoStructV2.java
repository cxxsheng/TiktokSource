package com.bytedance.kmp.aweme;

import X.C366560EIp;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CommonAnchorBasicInfoStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final AnchorIconInfoV2 LIZJ;
    public final AnchorTextInfoV2 LIZLLL;
    public final AnchorTextInfoV2 LJ;
    public final AnchorTextInfoV2 LJFF;
    public final AnchorTextInfoV2 LJI;
    public final AnchorTextInfoV2 LJII;
    public final AnchorAnimationV2 LJIIIIZZ;
    public final AnchorActionV2 LJIIIZ;
    public final AnchorContainerV2 LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final Integer LJIILIIL;
    public final AnchorDisplayStrategyV2 LJIILJJIL;

    public static final class Companion {
        public final KSerializer<CommonAnchorBasicInfoStructV2> serializer() {
            return C366560EIp.LIZ;
        }
    }

    public CommonAnchorBasicInfoStructV2() {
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
    }

    public CommonAnchorBasicInfoStructV2(int i, String str, String str2, AnchorIconInfoV2 anchorIconInfoV2, AnchorTextInfoV2 anchorTextInfoV2, AnchorTextInfoV2 anchorTextInfoV22, AnchorTextInfoV2 anchorTextInfoV23, AnchorTextInfoV2 anchorTextInfoV24, AnchorTextInfoV2 anchorTextInfoV25, AnchorAnimationV2 anchorAnimationV2, AnchorActionV2 anchorActionV2, AnchorContainerV2 anchorContainerV2, String str3, String str4, Integer num, AnchorDisplayStrategyV2 anchorDisplayStrategyV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366560EIp.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = anchorIconInfoV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = anchorTextInfoV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = anchorTextInfoV22;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = anchorTextInfoV23;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = anchorTextInfoV24;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = anchorTextInfoV25;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = anchorAnimationV2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = anchorActionV2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = anchorContainerV2;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str3;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str4;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = num;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = anchorDisplayStrategyV2;
        }
    }
}
