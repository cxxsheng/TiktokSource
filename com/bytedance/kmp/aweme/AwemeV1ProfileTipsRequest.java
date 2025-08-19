package com.bytedance.kmp.aweme;

import X.C0EPK;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1ProfileTipsRequest {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C0EPK.LIZ)};
    public final List<GetTaskParams> LIZ;

    public static final class Companion {
        public final KSerializer<AwemeV1ProfileTipsRequest> serializer() {
            return AwemeV1ProfileTipsRequest$$serializer.LIZ;
        }
    }

    public AwemeV1ProfileTipsRequest() {
        this.LIZ = null;
    }

    public AwemeV1ProfileTipsRequest(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, AwemeV1ProfileTipsRequest$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
