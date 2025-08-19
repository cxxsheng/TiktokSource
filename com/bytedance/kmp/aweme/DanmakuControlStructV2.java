package com.bytedance.kmp.aweme;

import X.C0EGP;
import X.C0EGQ;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class DanmakuControlStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIILIIL = {null, null, null, null, null, null, null, null, new ArrayListSerializer(C0EGP.LIZ), null, null, null, null};
    public final Boolean LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Boolean LJI;
    public final Long LJII;
    public final List<DanmakuAcivityStructV2> LJIIIIZZ;
    public final String LJIIIZ;
    public final Integer LJIIJ;
    public final String LJIIJJI;
    public final DanmakuPostGuideStructV2 LJIIL;

    public static final class Companion {
        public final KSerializer<DanmakuControlStructV2> serializer() {
            return C0EGQ.LIZ;
        }
    }

    public DanmakuControlStructV2() {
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
    }

    public DanmakuControlStructV2(int i, Boolean bool, Integer num, Boolean bool2, String str, Integer num2, Integer num3, Boolean bool3, Long l, List list, String str2, Integer num4, String str3, DanmakuPostGuideStructV2 danmakuPostGuideStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EGQ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bool3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = l;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = list;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = num4;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str3;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = danmakuPostGuideStructV2;
        }
    }
}
