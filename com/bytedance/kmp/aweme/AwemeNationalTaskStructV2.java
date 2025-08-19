package com.bytedance.kmp.aweme;

import X.C364850ECa;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeNationalTaskStructV2 {
    public static final Companion Companion = new Companion();
    public final NationalTaskLinkStructV2 LIZ;
    public final LiveAppointmentStructV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<AwemeNationalTaskStructV2> serializer() {
            return C364850ECa.LIZ;
        }
    }

    public AwemeNationalTaskStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public AwemeNationalTaskStructV2(int i, NationalTaskLinkStructV2 nationalTaskLinkStructV2, LiveAppointmentStructV2 liveAppointmentStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364850ECa.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = nationalTaskLinkStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = liveAppointmentStructV2;
        }
    }
}
