package com.bytedance.kmp.shopping.live.model;

import X.C368500EQb;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ECHotAtmosphere {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJJI;
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final List<String> LJIIIIZZ;
    public final List<String> LJIIIZ;
    public final String LJIIJ;

    public static final class Companion {
        public final KSerializer<ECHotAtmosphere> serializer() {
            return C368500EQb.LIZ;
        }
    }

    public ECHotAtmosphere() {
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJIIJJI = new KSerializer[]{null, null, null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), null};
    }

    public ECHotAtmosphere(int i, String str, int i2, String str2, String str3, String str4, int i3, int i4, int i5, List list, List list2, String str5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368500EQb.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = 0;
        } else {
            this.LIZIZ = i2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str4;
        }
        if ((i & 32) == 0) {
            this.LJFF = 0;
        } else {
            this.LJFF = i3;
        }
        if ((i & 64) == 0) {
            this.LJI = 0;
        } else {
            this.LJI = i4;
        }
        if ((i & 128) == 0) {
            this.LJII = 0;
        } else {
            this.LJII = i5;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = list;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = list2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str5;
        }
    }
}
