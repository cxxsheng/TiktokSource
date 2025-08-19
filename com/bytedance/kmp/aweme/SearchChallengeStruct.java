package com.bytedance.kmp.aweme;

import X.C0E80;
import X.C0E9L;
import X.C365040ECt;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchChallengeStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {null, new ArrayListSerializer(C365040ECt.LIZ), null, new ArrayListSerializer(C0E80.LIZ), null};
    public final ChallengeStructV2 LIZ;
    public final List<PositionStructV2> LIZIZ;
    public final String LIZJ;
    public final List<AwemeStructV2> LIZLLL;
    public final RawMapStruct LJ;

    public static final class Companion {
        public final KSerializer<SearchChallengeStruct> serializer() {
            return C0E9L.LIZ;
        }
    }

    public SearchChallengeStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public SearchChallengeStruct(int i, ChallengeStructV2 challengeStructV2, List list, String str, List list2, RawMapStruct rawMapStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9L.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = challengeStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = rawMapStruct;
        }
    }
}
