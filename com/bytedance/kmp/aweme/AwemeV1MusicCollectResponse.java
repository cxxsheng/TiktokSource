package com.bytedance.kmp.aweme;

import X.C367740ENd;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1MusicCollectResponse {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<AwemeV1MusicCollectResponse> serializer() {
            return C367740ENd.LIZ;
        }
    }

    public AwemeV1MusicCollectResponse() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public AwemeV1MusicCollectResponse(int i, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367740ENd.LIZIZ);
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
    }
}
