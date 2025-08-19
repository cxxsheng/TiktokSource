package com.bytedance.kmp.aweme;

import X.C0ELN;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TimerVideoInfo {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<TimerVideoInfo> serializer() {
            return C0ELN.LIZ;
        }
    }

    public TimerVideoInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public TimerVideoInfo(int i, Integer num, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ELN.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
