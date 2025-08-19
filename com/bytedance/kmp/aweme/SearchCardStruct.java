package com.bytedance.kmp.aweme;

import X.C0EMG;
import X.C366300EHp;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchCardStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ = {null, new ArrayListSerializer(C366300EHp.LIZ), null, null, null, null, null, null, null};
    public final String LIZ;
    public final List<SearchCardInfoStruct> LIZIZ;
    public final SearchCardConfig LIZJ;
    public final SearchCardConfig LIZLLL;
    public final Boolean LJ;
    public final Long LJFF;
    public final Long LJI;
    public final Long LJII;
    public final String LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<SearchCardStruct> serializer() {
            return C0EMG.LIZ;
        }
    }

    public SearchCardStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }

    public SearchCardStruct(int i, String str, List list, SearchCardConfig searchCardConfig, SearchCardConfig searchCardConfig2, Boolean bool, Long l, Long l2, Long l3, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EMG.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = searchCardConfig;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = searchCardConfig2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = bool;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = l2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = l3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str2;
        }
    }
}
