package com.bytedance.kmp.aweme;

import X.C364400EAh;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AdmireAuthV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<AdmireAuthV2> serializer() {
            return C364400EAh.LIZ;
        }
    }

    public AdmireAuthV2() {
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

    public AdmireAuthV2(int i, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364400EAh.LIZIZ);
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
            this.LIZJ = num3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num5;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num6;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num7;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num8;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num9;
        }
    }
}
