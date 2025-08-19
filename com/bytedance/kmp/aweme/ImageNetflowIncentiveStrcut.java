package com.bytedance.kmp.aweme;

import X.C365260EDp;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ImageNetflowIncentiveStrcut {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<ImageNetflowIncentiveStrcut> serializer() {
            return C365260EDp.LIZ;
        }
    }

    public ImageNetflowIncentiveStrcut() {
        this.LIZ = null;
    }

    public ImageNetflowIncentiveStrcut(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365260EDp.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
