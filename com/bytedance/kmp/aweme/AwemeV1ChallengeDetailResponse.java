package com.bytedance.kmp.aweme;

import X.C0E80;
import X.C0EEI;
import X.C0ENE;
import X.C0ENZ;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1ChallengeDetailResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, null, new ArrayListSerializer(C0ENE.LIZ), null, new ArrayListSerializer(C0E80.LIZ), new ArrayListSerializer(C0EEI.LIZ)};
    public final ChallengeStructV2 LIZ;
    public final Integer LIZIZ;
    public final List<RelatedChallengeMusicStruct> LIZJ;
    public final String LIZLLL;
    public final List<AwemeStructV2> LJ;
    public final List<RawMapStruct> LJFF;

    public static final class Companion {
        public final KSerializer<AwemeV1ChallengeDetailResponse> serializer() {
            return C0ENZ.LIZ;
        }
    }

    public AwemeV1ChallengeDetailResponse() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public AwemeV1ChallengeDetailResponse(int i, ChallengeStructV2 challengeStructV2, Integer num, List list, String str, List list2, List list3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ENZ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = challengeStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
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
    }
}
