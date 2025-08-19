package com.bytedance.kmp.aweme;

import X.C0ELX;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class EntPreAccessDataStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIIZZ;
    public final Integer LIZ;
    public final int[] LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final List<String> LJI;
    public final List<String> LJII;

    public static final class Companion {
        public final KSerializer<EntPreAccessDataStructV2> serializer() {
            return C0ELX.LIZ;
        }
    }

    public EntPreAccessDataStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJIIIIZZ = new KSerializer[]{null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer)};
    }

    public EntPreAccessDataStructV2(int i, Integer num, int[] iArr, String str, String str2, Long l, Long l2, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ELX.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = iArr;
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
            this.LJ = l;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = list2;
        }
    }
}
