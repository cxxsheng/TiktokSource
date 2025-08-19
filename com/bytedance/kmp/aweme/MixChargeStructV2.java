package com.bytedance.kmp.aweme;

import X.C0ER2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MixChargeStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Boolean LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Boolean LJFF;
    public final String LJI;
    public final Long LJII;
    public final long[] LJIIIIZZ;
    public final long[] LJIIIZ;

    public static final class Companion {
        public final KSerializer<MixChargeStructV2> serializer() {
            return C0ER2.LIZ;
        }
    }

    public MixChargeStructV2() {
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
    }

    public MixChargeStructV2(int i, Integer num, Boolean bool, Integer num2, Integer num3, Integer num4, Boolean bool2, String str, Long l, long[] jArr, long[] jArr2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ER2.LIZIZ);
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
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num4;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = bool2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = l;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = jArr;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = jArr2;
        }
    }
}
