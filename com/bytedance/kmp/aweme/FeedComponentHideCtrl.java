package com.bytedance.kmp.aweme;

import X.C363890E8i;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class FeedComponentHideCtrl {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIILLIIL;
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public final Boolean LJI;
    public final Boolean LJII;
    public final Boolean LJIIIIZZ;
    public final List<String> LJIIIZ;
    public final List<String> LJIIJ;
    public final Boolean LJIIJJI;
    public final Integer LJIIL;
    public final Integer LJIILIIL;
    public final Integer LJIILJJIL;
    public final Integer LJIILL;

    public static final class Companion {
        public final KSerializer<FeedComponentHideCtrl> serializer() {
            return C363890E8i.LIZ;
        }
    }

    public FeedComponentHideCtrl() {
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
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJIILLIIL = new KSerializer[]{null, null, null, null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), null, null, null, null, null};
    }

    public FeedComponentHideCtrl(int i, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, List list, List list2, Boolean bool10, Integer num, Integer num2, Integer num3, Integer num4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C363890E8i.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = bool5;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = bool6;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bool7;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = bool8;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = bool9;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = list;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = list2;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = bool10;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = num;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = num2;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = num3;
        }
        if ((i & 32768) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = num4;
        }
    }
}
