package com.bytedance.kmp.aweme;

import X.C0EE1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AdChargePassiveUnlockConfigV2 {
    public static final Companion Companion = new Companion();
    public final PassiveUnlockBtnConfigV2 LIZ;
    public final PassiveUnlockBtnConfigV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<AdChargePassiveUnlockConfigV2> serializer() {
            return C0EE1.LIZ;
        }
    }

    public AdChargePassiveUnlockConfigV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public AdChargePassiveUnlockConfigV2(int i, PassiveUnlockBtnConfigV2 passiveUnlockBtnConfigV2, PassiveUnlockBtnConfigV2 passiveUnlockBtnConfigV22) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EE1.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = passiveUnlockBtnConfigV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = passiveUnlockBtnConfigV22;
        }
    }
}
