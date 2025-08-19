package com.bytedance.kmp.aweme;

import X.C0ED9;
import X.C0EID;
import X.C0EIE;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiScoreInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIIZZ = {null, null, null, null, new ArrayListSerializer(C0EID.LIZ), new ArrayListSerializer(C0ED9.LIZ), null, null};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final RateCntTextStruct LIZLLL;
    public final List<ScoreIconStruct> LJ;
    public final List<ScoreIconUriMap> LJFF;
    public final String LJI;
    public final String LJII;

    public static final class Companion {
        public final KSerializer<PoiScoreInfo> serializer() {
            return C0EIE.LIZ;
        }
    }

    public PoiScoreInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public PoiScoreInfo(int i, String str, String str2, String str3, RateCntTextStruct rateCntTextStruct, List list, List list2, String str4, String str5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EIE.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = rateCntTextStruct;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = list;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str4;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str5;
        }
    }
}
