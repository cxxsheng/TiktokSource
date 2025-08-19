package com.bytedance.kmp.aweme;

import X.C368450EPw;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ProductDebugInfo {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public final Boolean LJI;
    public final String LJII;
    public final Long LJIIIIZZ;
    public final String LJIIIZ;
    public final Long LJIIJ;
    public final String LJIIJJI;
    public final Long LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final Boolean LJIIZILJ;
    public final String LJIJ;

    public static final class Companion {
        public final KSerializer<ProductDebugInfo> serializer() {
            return C368450EPw.LIZ;
        }
    }

    public ProductDebugInfo() {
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
    }

    public ProductDebugInfo(int i, Long l, String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, String str4, Long l2, String str5, Long l3, String str6, Long l4, String str7, String str8, String str9, String str10, Boolean bool4, String str11) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368450EPw.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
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
            this.LJ = null;
        } else {
            this.LJ = bool;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = bool2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bool3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = l2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str5;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = l3;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str6;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = l4;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str7;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str8;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = str9;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str10;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = bool4;
        }
        if ((i & 262144) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = str11;
        }
    }
}
