package com.bytedance.kmp.aweme;

import X.C0EDM;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class HotsoonInfoAwemeV2 {
    public static final Companion Companion = new Companion();
    public final HotsoonDoubleFlowCardUiV2 LIZ;
    public final HotsoonIncentiveTaskCardV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<HotsoonInfoAwemeV2> serializer() {
            return C0EDM.LIZ;
        }
    }

    public HotsoonInfoAwemeV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public HotsoonInfoAwemeV2(int i, HotsoonDoubleFlowCardUiV2 hotsoonDoubleFlowCardUiV2, HotsoonIncentiveTaskCardV2 hotsoonIncentiveTaskCardV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EDM.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = hotsoonDoubleFlowCardUiV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = hotsoonIncentiveTaskCardV2;
        }
    }
}
