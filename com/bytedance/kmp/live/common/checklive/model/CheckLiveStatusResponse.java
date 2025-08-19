package com.bytedance.kmp.live.common.checklive.model;

import X.C0EHT;
import X.C0EHU;
import X.C0EHV;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CheckLiveStatusResponse extends C0EHU {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C0EHV.LIZ)};
    public final List<CheckLiveStatusResponseData> LIZ;

    public static final class Companion {
        public final KSerializer<CheckLiveStatusResponse> serializer() {
            return C0EHT.LIZ;
        }
    }

    public CheckLiveStatusResponse() {
    }

    public CheckLiveStatusResponse(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EHT.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
