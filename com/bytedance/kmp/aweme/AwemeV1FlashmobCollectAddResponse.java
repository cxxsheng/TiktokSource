package com.bytedance.kmp.aweme;

import X.C367720ENb;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1FlashmobCollectAddResponse {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<AwemeV1FlashmobCollectAddResponse> serializer() {
            return C367720ENb.LIZ;
        }
    }

    public AwemeV1FlashmobCollectAddResponse() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public AwemeV1FlashmobCollectAddResponse(int i, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367720ENb.LIZIZ);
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
