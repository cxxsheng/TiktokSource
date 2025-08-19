package com.bytedance.kmp.aweme;

import X.C365550EEs;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class HotsoonDoubleFlowCardUiV2 {
    public static final Companion Companion = new Companion();
    public final HotsoonDoubleFlowCardInfoPanelV2 LIZ;
    public final Double LIZIZ;

    public static final class Companion {
        public final KSerializer<HotsoonDoubleFlowCardUiV2> serializer() {
            return C365550EEs.LIZ;
        }
    }

    public HotsoonDoubleFlowCardUiV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public HotsoonDoubleFlowCardUiV2(int i, HotsoonDoubleFlowCardInfoPanelV2 hotsoonDoubleFlowCardInfoPanelV2, Double d) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365550EEs.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = hotsoonDoubleFlowCardInfoPanelV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = d;
        }
    }
}
