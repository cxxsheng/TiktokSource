package com.bytedance.kmp.aweme;

import X.C2394151Ih8;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes50.dex */
public final class AwemeCommerceStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;
    public final Integer LJ;
    public final Boolean LJFF;
    public final Integer LJI;
    public final Boolean LJII;
    public final DouplusToastStructV3 LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final Boolean LJIIJ;
    public final Boolean LJIIJJI;
    public final Boolean LJIIL;
    public final Boolean LJIILIIL;
    public final String LJIILJJIL;
    public final Long LJIILL;
    public final Long LJIILLIIL;
    public final Boolean LJIIZILJ;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<AwemeCommerceStructV2> serializer() {
            return C2394151Ih8.LIZ;
        }
    }

    public AwemeCommerceStructV2() {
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
    }

    public AwemeCommerceStructV2(int i, Integer num, Integer num2, Boolean bool, Boolean bool2, Integer num3, Boolean bool3, Integer num4, Boolean bool4, DouplusToastStructV3 douplusToastStructV3, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, String str, Long l, Long l2, Boolean bool10) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C2394151Ih8.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = bool3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num4;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = bool4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = douplusToastStructV3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = bool5;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = bool6;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = bool7;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = bool8;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = bool9;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = l;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = l2;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = bool10;
        }
    }
}
