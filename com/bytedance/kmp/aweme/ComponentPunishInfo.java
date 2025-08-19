package com.bytedance.kmp.aweme;

import X.C0EH0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ComponentPunishInfo {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Boolean LIZIZ;

    public static final class Companion {
        public final KSerializer<ComponentPunishInfo> serializer() {
            return C0EH0.LIZ;
        }
    }

    public ComponentPunishInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ComponentPunishInfo(int i, Boolean bool, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EH0.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
    }
}
