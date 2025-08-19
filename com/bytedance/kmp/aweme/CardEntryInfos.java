package com.bytedance.kmp.aweme;

import X.C0EPF;
import X.C368190EOw;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CardEntryInfos {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII;
    public final int[] LIZ;
    public final List<CardEntryStruct> LIZIZ;
    public final int[] LIZJ;
    public final int[] LIZLLL;
    public final List<CardEntryStruct> LJ;
    public final List<CardEntryStruct> LJFF;
    public final Integer LJI;

    public static final class Companion {
        public final KSerializer<CardEntryInfos> serializer() {
            return C0EPF.LIZ;
        }
    }

    public CardEntryInfos() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    static {
        C368190EOw c368190EOw = C368190EOw.LIZ;
        LJII = new KSerializer[]{null, new ArrayListSerializer(c368190EOw), null, null, new ArrayListSerializer(c368190EOw), new ArrayListSerializer(c368190EOw), null};
    }

    public CardEntryInfos(int i, int[] iArr, List list, int[] iArr2, int[] iArr3, List list2, List list3, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EPF.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = iArr;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = iArr2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = iArr3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = list2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num;
        }
    }
}
