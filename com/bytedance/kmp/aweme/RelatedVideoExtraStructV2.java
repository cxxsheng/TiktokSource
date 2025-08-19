package com.bytedance.kmp.aweme;

import X.C364000E8t;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RelatedVideoExtraStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final String LJFF;
    public final String LJI;
    public final FallCardCoverBgColorV2 LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public static final class Companion {
        public final KSerializer<RelatedVideoExtraStructV2> serializer() {
            return C364000E8t.LIZ;
        }
    }

    public RelatedVideoExtraStructV2() {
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

    public RelatedVideoExtraStructV2(int i, String str, String str2, String str3, String str4, Integer num, String str5, String str6, FallCardCoverBgColorV2 fallCardCoverBgColorV2, String str7, String str8) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364000E8t.LIZIZ);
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
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str5;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str6;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = fallCardCoverBgColorV2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str7;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str8;
        }
    }
}
