package com.bytedance.kmp.aweme;

import X.C0EGL;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MarketingExpressMetadata {
    public static final Companion Companion = new Companion();
    public final MarketingExpressLabel LIZ;

    public static final class Companion {
        public final KSerializer<MarketingExpressMetadata> serializer() {
            return C0EGL.LIZ;
        }
    }

    public MarketingExpressMetadata() {
        this.LIZ = null;
    }

    public MarketingExpressMetadata(int i, MarketingExpressLabel marketingExpressLabel) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EGL.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = marketingExpressLabel;
        }
    }
}
