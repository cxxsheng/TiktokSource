package com.bytedance.kmp.aweme;

import X.C368560EQh;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SecKillStruct {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Integer LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Boolean LJI;
    public final Boolean LJII;
    public final Long LJIIIIZZ;
    public final String LJIIIZ;
    public final Long LJIIJ;
    public final Long LJIIJJI;

    public static final class Companion {
        public final KSerializer<SecKillStruct> serializer() {
            return C368560EQh.LIZ;
        }
    }

    public SecKillStruct() {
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
    }

    public SecKillStruct(int i, Integer num, Long l, Long l2, Integer num2, Long l3, Long l4, Boolean bool, Boolean bool2, Long l5, String str, Long l6, Long l7) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368560EQh.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bool;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = bool2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = l5;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = l6;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = l7;
        }
    }
}
