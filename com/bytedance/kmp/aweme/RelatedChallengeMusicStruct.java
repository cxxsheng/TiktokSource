package com.bytedance.kmp.aweme;

import X.C0ENE;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RelatedChallengeMusicStruct {
    public static final Companion Companion = new Companion();
    public final MusicStructV2 LIZ;
    public final ChallengeStructV2 LIZIZ;
    public final Integer LIZJ;

    public static final class Companion {
        public final KSerializer<RelatedChallengeMusicStruct> serializer() {
            return C0ENE.LIZ;
        }
    }

    public RelatedChallengeMusicStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public RelatedChallengeMusicStruct(int i, MusicStructV2 musicStructV2, ChallengeStructV2 challengeStructV2, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ENE.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = musicStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = challengeStructV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
    }
}
