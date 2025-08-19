package com.bytedance.kmp.aweme;

import X.C0EIX;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchPoiConfig {
    public static final Companion Companion = new Companion();
    public final BubbleConfig LIZ;

    public static final class Companion {
        public final KSerializer<SearchPoiConfig> serializer() {
            return C0EIX.LIZ;
        }
    }

    public SearchPoiConfig() {
        this.LIZ = null;
    }

    public SearchPoiConfig(int i, BubbleConfig bubbleConfig) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EIX.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bubbleConfig;
        }
    }
}
