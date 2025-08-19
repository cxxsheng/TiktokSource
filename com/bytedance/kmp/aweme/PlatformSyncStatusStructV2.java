package com.bytedance.kmp.aweme;

import X.C0EJU;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PlatformSyncStatusStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;

    public static final class Companion {
        public final KSerializer<PlatformSyncStatusStructV2> serializer() {
            return C0EJU.LIZ;
        }
    }

    public PlatformSyncStatusStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public PlatformSyncStatusStructV2(int i, Boolean bool, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJU.LIZIZ);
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
            this.LIZJ = bool;
        }
    }
}
