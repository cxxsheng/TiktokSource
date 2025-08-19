package com.bytedance.kmp.aweme;

import X.C0ER1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MixStatisStructV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Integer LJI;
    public final Long LJII;

    public static final class Companion {
        public final KSerializer<MixStatisStructV2> serializer() {
            return C0ER1.LIZ;
        }
    }

    public MixStatisStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public MixStatisStructV2(int i, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Integer num, Long l7) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ER1.LIZIZ);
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
            this.LIZJ = l3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l5;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l6;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = l7;
        }
    }
}
