package com.bytedance.kmp.aweme;

import X.C0EF1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveRoomStructV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<LiveRoomStructV2> serializer() {
            return C0EF1.LIZ;
        }
    }

    public LiveRoomStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public LiveRoomStructV2(int i, Integer num, Long l, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EF1.LIZIZ);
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
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
    }
}
