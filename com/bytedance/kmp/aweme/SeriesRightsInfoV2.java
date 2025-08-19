package com.bytedance.kmp.aweme;

import X.C365680EFf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesRightsInfoV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;

    public static final class Companion {
        public final KSerializer<SeriesRightsInfoV2> serializer() {
            return C365680EFf.LIZ;
        }
    }

    public SeriesRightsInfoV2() {
        this.LIZ = null;
    }

    public SeriesRightsInfoV2(int i, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365680EFf.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
    }
}
