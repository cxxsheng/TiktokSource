package com.bytedance.kmp.aweme;

import X.C0EQ9;
import X.C2401031IsE;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1UserMusicCollectResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJ = {null, null, new ArrayListSerializer(C2401031IsE.LIZ), null, null, null, null, null, null, null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final List<MusicStructV2> LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final CollectDiversionStruct LJFF;
    public final CollectDiversionReport LJI;
    public final String LJII;
    public final ExtraStructV2 LJIIIIZZ;
    public final LogPbStructV2 LJIIIZ;

    public static final class Companion {
        public final KSerializer<AwemeV1UserMusicCollectResponse> serializer() {
            return C0EQ9.LIZ;
        }
    }

    public AwemeV1UserMusicCollectResponse() {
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

    public AwemeV1UserMusicCollectResponse(int i, Integer num, String str, List list, Integer num2, Integer num3, CollectDiversionStruct collectDiversionStruct, CollectDiversionReport collectDiversionReport, String str2, ExtraStructV2 extraStructV2, LogPbStructV2 logPbStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQ9.LIZIZ);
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
            this.LJFF = collectDiversionStruct;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = collectDiversionReport;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = extraStructV2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = logPbStructV2;
        }
    }
}
