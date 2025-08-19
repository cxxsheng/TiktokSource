package com.bytedance.kmp.aweme;

import X.C958430awI;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class AwemeV1TrendsDetailResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, null, new ArrayListSerializer(TrendsInfoV2$$serializer.LIZ), null, null, null, null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final List<TrendsInfoV2> LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public static final class Companion {
        public final KSerializer<AwemeV1TrendsDetailResponse> serializer() {
            return C958430awI.LIZ;
        }
    }

    public AwemeV1TrendsDetailResponse() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public AwemeV1TrendsDetailResponse(int i, Integer num, String str, List list, String str2, String str3, String str4, String str5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958430awI.LIZIZ);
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
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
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
            this.LJI = str5;
        }
    }
}
