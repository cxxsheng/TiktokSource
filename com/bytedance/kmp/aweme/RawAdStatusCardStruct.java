package com.bytedance.kmp.aweme;

import X.C0EQW;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RawAdStatusCardStruct {
    public static final Companion Companion = new Companion();
    public final RawAdCardStruct LIZ;
    public final RawAdCardStruct LIZIZ;
    public final RawAdCardStruct LIZJ;
    public final RawAdCardStruct LIZLLL;
    public final RawAdCardStruct LJ;
    public final RawAdCardStruct LJFF;
    public final RawAdCardStruct LJI;
    public final RawAdCardStruct LJII;
    public final RawAdCardStruct LJIIIIZZ;
    public final RawAdCardStruct LJIIIZ;

    public static final class Companion {
        public final KSerializer<RawAdStatusCardStruct> serializer() {
            return C0EQW.LIZ;
        }
    }

    public RawAdStatusCardStruct() {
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

    public RawAdStatusCardStruct(int i, RawAdCardStruct rawAdCardStruct, RawAdCardStruct rawAdCardStruct2, RawAdCardStruct rawAdCardStruct3, RawAdCardStruct rawAdCardStruct4, RawAdCardStruct rawAdCardStruct5, RawAdCardStruct rawAdCardStruct6, RawAdCardStruct rawAdCardStruct7, RawAdCardStruct rawAdCardStruct8, RawAdCardStruct rawAdCardStruct9, RawAdCardStruct rawAdCardStruct10) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQW.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = rawAdCardStruct;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = rawAdCardStruct2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = rawAdCardStruct3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = rawAdCardStruct4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = rawAdCardStruct5;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = rawAdCardStruct6;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = rawAdCardStruct7;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = rawAdCardStruct8;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = rawAdCardStruct9;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = rawAdCardStruct10;
        }
    }
}
