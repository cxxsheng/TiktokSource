package com.bytedance.kmp.aweme;

import X.C0EP6;
import X.C0EP7;
import X.C366530EIm;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiAwemeTagRateCardStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIILIIL = {null, null, null, new ArrayListSerializer(C0EP6.LIZ), null, null, null, null, null, null, new ArrayListSerializer(C366530EIm.LIZ), null, null};
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<PoiTagRateGradeStructV2> LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Boolean LJI;
    public final Integer LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final List<PoiTagRateCardExpGroupStruct> LJIIJ;
    public final PoiAwemeTagRateClientConfigStruct LJIIJJI;
    public final String LJIIL;

    public static final class Companion {
        public final KSerializer<PoiAwemeTagRateCardStruct> serializer() {
            return C0EP7.LIZ;
        }
    }

    public PoiAwemeTagRateCardStruct() {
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

    public PoiAwemeTagRateCardStruct(int i, Long l, String str, String str2, List list, String str3, String str4, Boolean bool, Integer num, String str5, String str6, List list2, PoiAwemeTagRateClientConfigStruct poiAwemeTagRateClientConfigStruct, String str7) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EP7.LIZIZ);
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
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bool;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str5;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str6;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = list2;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = poiAwemeTagRateClientConfigStruct;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str7;
        }
    }
}
