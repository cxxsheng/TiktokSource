package com.bytedance.kmp.aweme;

import X.C960960b0N;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes17.dex */
public final class BigThumbV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIL;
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Long LJI;
    public final Double LJII;
    public final Double LJIIIIZZ;
    public final String LJIIIZ;
    public final List<String> LJIIJ;
    public final List<String> LJIIJJI;

    public static final class Companion {
        public final KSerializer<BigThumbV2> serializer() {
            return C960960b0N.LIZ;
        }
    }

    public BigThumbV2() {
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

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJIIL = new KSerializer[]{null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer)};
    }

    public BigThumbV2(int i, Long l, String str, String str2, Long l2, Long l3, Long l4, Long l5, Double d, Double d2, String str3, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C960960b0N.LIZIZ);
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
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l2;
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
            this.LJII = d;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = d2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str3;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = list;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = list2;
        }
    }
}
