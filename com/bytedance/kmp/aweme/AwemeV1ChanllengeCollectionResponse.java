package com.bytedance.kmp.aweme;

import X.C2394361IhT;
import X.C368140EOr;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1ChanllengeCollectionResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, null, new ArrayListSerializer(C2394361IhT.LIZ), null, null, null, null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final List<ChallengeStructV2> LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final ExtraStructV2 LJFF;
    public final LogPbStructV2 LJI;

    public static final class Companion {
        public final KSerializer<AwemeV1ChanllengeCollectionResponse> serializer() {
            return C368140EOr.LIZ;
        }
    }

    public AwemeV1ChanllengeCollectionResponse() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public AwemeV1ChanllengeCollectionResponse(int i, Integer num, String str, List list, Integer num2, Integer num3, ExtraStructV2 extraStructV2, LogPbStructV2 logPbStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368140EOr.LIZIZ);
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
            this.LJFF = extraStructV2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = logPbStructV2;
        }
    }
}
