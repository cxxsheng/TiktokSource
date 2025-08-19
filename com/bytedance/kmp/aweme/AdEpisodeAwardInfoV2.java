package com.bytedance.kmp.aweme;

import X.C363910E8k;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AdEpisodeAwardInfoV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Long LJI;
    public final Long LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public static final class Companion {
        public final KSerializer<AdEpisodeAwardInfoV2> serializer() {
            return C363910E8k.LIZ;
        }
    }

    public AdEpisodeAwardInfoV2() {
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
    }

    public AdEpisodeAwardInfoV2(int i, Long l, String str, Long l2, String str2, Long l3, Long l4, Long l5, Long l6, Integer num, String str3, String str4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C363910E8k.LIZIZ);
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
            this.LIZJ = l2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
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
            this.LJI = l5;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = l6;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str3;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str4;
        }
    }
}
