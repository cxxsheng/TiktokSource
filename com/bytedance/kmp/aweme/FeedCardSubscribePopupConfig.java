package com.bytedance.kmp.aweme;

import X.C0EM3;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FeedCardSubscribePopupConfig {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final FeedCardSubscribePopupThumbnailConfig LJ;

    public static final class Companion {
        public final KSerializer<FeedCardSubscribePopupConfig> serializer() {
            return C0EM3.LIZ;
        }
    }

    public FeedCardSubscribePopupConfig() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public FeedCardSubscribePopupConfig(int i, String str, String str2, String str3, String str4, FeedCardSubscribePopupThumbnailConfig feedCardSubscribePopupThumbnailConfig) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EM3.LIZIZ);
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
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = feedCardSubscribePopupThumbnailConfig;
        }
    }
}
