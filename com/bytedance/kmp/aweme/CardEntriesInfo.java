package com.bytedance.kmp.aweme;

import X.C368190EOw;
import X.C958020avd;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class CardEntriesInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJJI;
    public final List<CardEntryStruct> LIZ;
    public final List<CardEntryStruct> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final int[] LJFF;
    public final List<CardEntryStruct> LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Integer LJIIJ;

    public static final class Companion {
        public final KSerializer<CardEntriesInfo> serializer() {
            return C958020avd.LIZ;
        }
    }

    public CardEntriesInfo() {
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

    static {
        C368190EOw c368190EOw = C368190EOw.LIZ;
        LJIIJJI = new KSerializer[]{new ArrayListSerializer(c368190EOw), new ArrayListSerializer(c368190EOw), null, null, null, null, new ArrayListSerializer(c368190EOw), null, null, null, null};
    }

    public CardEntriesInfo(int i, List list, List list2, String str, String str2, Integer num, int[] iArr, List list3, Integer num2, Integer num3, Integer num4, Integer num5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958020avd.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = iArr;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = num4;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = num5;
        }
    }
}
