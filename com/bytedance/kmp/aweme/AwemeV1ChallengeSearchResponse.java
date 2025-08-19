package com.bytedance.kmp.aweme;

import X.C0E9L;
import X.C0ERH;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1ChallengeSearchResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIILLIIL = {new ArrayListSerializer(C0E9L.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final List<SearchChallengeStruct> LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final Boolean LIZLLL;
    public final Integer LJ;
    public final String LJFF;
    public final Integer LJI;
    public final SearchAdInfoStruct LJII;
    public final QueryCorrectInfo LJIIIIZZ;
    public final Integer LJIIIZ;
    public final SearchNilStruct LJIIJ;
    public final SearchNilTextStruct LJIIJJI;
    public final SuicidePrevent LJIIL;
    public final ExtraStructV2 LJIILIIL;
    public final LogPbStructV2 LJIILJJIL;
    public final RawMapStruct LJIILL;

    public static final class Companion {
        public final KSerializer<AwemeV1ChallengeSearchResponse> serializer() {
            return C0ERH.LIZ;
        }
    }

    public AwemeV1ChallengeSearchResponse() {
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
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
    }

    public AwemeV1ChallengeSearchResponse(int i, List list, Long l, Integer num, Boolean bool, Integer num2, String str, Integer num3, SearchAdInfoStruct searchAdInfoStruct, QueryCorrectInfo queryCorrectInfo, Integer num4, SearchNilStruct searchNilStruct, SearchNilTextStruct searchNilTextStruct, SuicidePrevent suicidePrevent, ExtraStructV2 extraStructV2, LogPbStructV2 logPbStructV2, RawMapStruct rawMapStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ERH.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = searchAdInfoStruct;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = queryCorrectInfo;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = num4;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = searchNilStruct;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = searchNilTextStruct;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = suicidePrevent;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = extraStructV2;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = logPbStructV2;
        }
        if ((i & 32768) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = rawMapStruct;
        }
    }
}
