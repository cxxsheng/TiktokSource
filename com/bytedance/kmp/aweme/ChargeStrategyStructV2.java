package com.bytedance.kmp.aweme;

import X.C0ER6;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ChargeStrategyStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Double LIZIZ;
    public final Boolean LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Double LJI;
    public final Integer LJII;
    public final String LJIIIIZZ;
    public final Long LJIIIZ;

    public static final class Companion {
        public final KSerializer<ChargeStrategyStructV2> serializer() {
            return C0ER6.LIZ;
        }
    }

    public ChargeStrategyStructV2() {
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

    public ChargeStrategyStructV2(int i, Integer num, Double d, Boolean bool, Integer num2, Integer num3, Integer num4, Double d2, Integer num5, String str, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ER6.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = d;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = d2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num5;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = l;
        }
    }
}
