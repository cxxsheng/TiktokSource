package com.bytedance.kmp.aweme;

import X.C364430EAk;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveAppointmentDetailV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;

    public static final class Companion {
        public final KSerializer<LiveAppointmentDetailV2> serializer() {
            return C364430EAk.LIZ;
        }
    }

    public LiveAppointmentDetailV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public LiveAppointmentDetailV2(int i, Long l, Long l2, Long l3, Long l4, Long l5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364430EAk.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l5;
        }
    }
}
