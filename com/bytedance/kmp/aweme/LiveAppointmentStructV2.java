package com.bytedance.kmp.aweme;

import X.C0ELG;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveAppointmentStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final LynxRawDataStructV2 LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Long LJI;

    public static final class Companion {
        public final KSerializer<LiveAppointmentStructV2> serializer() {
            return C0ELG.LIZ;
        }
    }

    public LiveAppointmentStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public LiveAppointmentStructV2(int i, String str, String str2, LynxRawDataStructV2 lynxRawDataStructV2, String str3, Integer num, Integer num2, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ELG.LIZIZ);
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
            this.LIZJ = lynxRawDataStructV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = l;
        }
    }
}
