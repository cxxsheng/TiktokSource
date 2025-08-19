package com.bytedance.kmp.aweme;

import X.C0EMR;
import X.C0EMT;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class PoiDcardControlStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJ = {null, null, null, null, null, null, new ArrayListSerializer(C0EMT.LIZ), new ArrayListSerializer(StringSerializer.INSTANCE), null, null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final PoiDcardRemoveConditionStructV2 LJFF;
    public final List<FreqControlRulesStructV2> LJI;
    public final List<String> LJII;
    public final PoiDcardInsertConditionV2 LJIIIIZZ;
    public final Integer LJIIIZ;

    public static final class Companion {
        public final KSerializer<PoiDcardControlStructV2> serializer() {
            return C0EMR.LIZ;
        }
    }

    public PoiDcardControlStructV2() {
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

    public PoiDcardControlStructV2(int i, Integer num, String str, String str2, Integer num2, Integer num3, PoiDcardRemoveConditionStructV2 poiDcardRemoveConditionStructV2, List list, List list2, PoiDcardInsertConditionV2 poiDcardInsertConditionV2, Integer num4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EMR.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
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
            this.LIZLLL = num2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = poiDcardRemoveConditionStructV2;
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
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = poiDcardInsertConditionV2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = num4;
        }
    }
}
