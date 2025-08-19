package com.bytedance.kmp.aweme;

import X.C365610EEy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LargeCardRoomInfo {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final String LIZIZ;
    public final LifeRoomProductInfo LIZJ;

    public static final class Companion {
        public final KSerializer<LargeCardRoomInfo> serializer() {
            return C365610EEy.LIZ;
        }
    }

    public LargeCardRoomInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public LargeCardRoomInfo(int i, Integer num, String str, LifeRoomProductInfo lifeRoomProductInfo) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365610EEy.LIZIZ);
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
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = lifeRoomProductInfo;
        }
    }
}
