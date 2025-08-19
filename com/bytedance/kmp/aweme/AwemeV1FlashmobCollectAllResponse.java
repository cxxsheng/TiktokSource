package com.bytedance.kmp.aweme;

import X.C367820ENl;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1FlashmobCollectAllResponse {
    public static final Companion Companion = new Companion();
    public final ColData LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<AwemeV1FlashmobCollectAllResponse> serializer() {
            return C367820ENl.LIZ;
        }
    }

    public AwemeV1FlashmobCollectAllResponse() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public AwemeV1FlashmobCollectAllResponse(int i, ColData colData, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367820ENl.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = colData;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
    }
}
