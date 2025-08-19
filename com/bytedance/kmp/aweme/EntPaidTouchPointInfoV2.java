package com.bytedance.kmp.aweme;

import X.C0EED;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EntPaidTouchPointInfoV2 {
    public static final Companion Companion = new Companion();
    public final SuctionBottomInfoV2 LIZ;

    public static final class Companion {
        public final KSerializer<EntPaidTouchPointInfoV2> serializer() {
            return C0EED.LIZ;
        }
    }

    public EntPaidTouchPointInfoV2() {
        this.LIZ = null;
    }

    public EntPaidTouchPointInfoV2(int i, SuctionBottomInfoV2 suctionBottomInfoV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EED.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = suctionBottomInfoV2;
        }
    }
}
