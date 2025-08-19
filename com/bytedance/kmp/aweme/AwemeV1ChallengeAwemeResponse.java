package com.bytedance.kmp.aweme;

import X.C0E80;
import X.C0ER8;
import X.C366510EIk;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1ChallengeAwemeResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {new ArrayListSerializer(C0E80.LIZ), null, null, null, null, null, new ArrayListSerializer(C366510EIk.LIZ)};
    public final List<AwemeStructV2> LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final List<MixCardStruct> LJI;

    public static final class Companion {
        public final KSerializer<AwemeV1ChallengeAwemeResponse> serializer() {
            return C0ER8.LIZ;
        }
    }

    public AwemeV1ChallengeAwemeResponse() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public AwemeV1ChallengeAwemeResponse(int i, List list, Long l, Integer num, Integer num2, String str, String str2, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ER8.LIZIZ);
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
            this.LIZLLL = num2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list2;
        }
    }
}
