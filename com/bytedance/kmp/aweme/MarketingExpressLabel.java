package com.bytedance.kmp.aweme;

import X.C0EGM;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MarketingExpressLabel {
    public static final Companion Companion = new Companion();
    public final MarketingLabelNew LIZ;
    public final MarketingLabelNew LIZIZ;

    public static final class Companion {
        public final KSerializer<MarketingExpressLabel> serializer() {
            return C0EGM.LIZ;
        }
    }

    public MarketingExpressLabel() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public MarketingExpressLabel(int i, MarketingLabelNew marketingLabelNew, MarketingLabelNew marketingLabelNew2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EGM.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = marketingLabelNew;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = marketingLabelNew2;
        }
    }
}
