package com.bytedance.kmp.aweme;

import X.C958300aw5;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class LivePreviewStructV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final Long LJFF;
    public final Integer LJI;
    public final Long LJII;
    public final long[] LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public static final class Companion {
        public final KSerializer<LivePreviewStructV2> serializer() {
            return C958300aw5.LIZ;
        }
    }

    public LivePreviewStructV2() {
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

    public LivePreviewStructV2(int i, Long l, Long l2, Integer num, Boolean bool, Boolean bool2, Long l3, Integer num2, Long l4, long[] jArr, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958300aw5.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = bool2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = l4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = jArr;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str2;
        }
    }
}
