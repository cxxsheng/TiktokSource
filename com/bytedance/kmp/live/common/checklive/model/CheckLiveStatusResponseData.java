package com.bytedance.kmp.live.common.checklive.model;

import X.C0EHV;
import X.C0EHW;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CheckLiveStatusResponseData {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {null, new ArrayListSerializer(C0EHW.LIZ)};
    public final Integer LIZ;
    public final List<UserLiveStatus> LIZIZ;

    public static final class Companion {
        public final KSerializer<CheckLiveStatusResponseData> serializer() {
            return C0EHV.LIZ;
        }
    }

    public CheckLiveStatusResponseData() {
    }

    public CheckLiveStatusResponseData(int i, Integer num, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EHV.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
    }
}
