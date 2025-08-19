package com.bytedance.kmp.aweme;

import X.C0E9Z;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PreloadStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Double LIZJ;
    public final Double LIZLLL;
    public final Double LJ;
    public final Double LJFF;
    public final Double LJI;
    public final Double LJII;
    public final Integer LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<PreloadStructV2> serializer() {
            return C0E9Z.LIZ;
        }
    }

    public PreloadStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }

    public PreloadStructV2(int i, Integer num, Integer num2, Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Integer num3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9Z.LIZIZ);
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
            this.LIZJ = d;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = d2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = d3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = d4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = d5;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = d6;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num3;
        }
    }
}
