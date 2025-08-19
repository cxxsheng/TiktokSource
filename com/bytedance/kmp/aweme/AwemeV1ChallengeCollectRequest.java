package com.bytedance.kmp.aweme;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1ChallengeCollectRequest {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;

    public static final class Companion {
        public final KSerializer<AwemeV1ChallengeCollectRequest> serializer() {
            return AwemeV1ChallengeCollectRequest$$serializer.LIZ;
        }
    }

    public AwemeV1ChallengeCollectRequest() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public AwemeV1ChallengeCollectRequest(int i, Integer num, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, AwemeV1ChallengeCollectRequest$$serializer.LIZIZ);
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
            this.LIZJ = num;
        }
    }
}
