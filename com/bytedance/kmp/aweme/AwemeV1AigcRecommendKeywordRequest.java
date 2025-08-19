package com.bytedance.kmp.aweme;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1AigcRecommendKeywordRequest {
    public static final Companion Companion = new Companion();
    public final Long LIZ;

    public AwemeV1AigcRecommendKeywordRequest() {
        this(0);
    }

    public static final class Companion {
        public final KSerializer<AwemeV1AigcRecommendKeywordRequest> serializer() {
            return AwemeV1AigcRecommendKeywordRequest$$serializer.LIZ;
        }
    }

    public AwemeV1AigcRecommendKeywordRequest(int i) {
        this.LIZ = null;
    }

    public AwemeV1AigcRecommendKeywordRequest(int i, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, AwemeV1AigcRecommendKeywordRequest$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
    }
}
