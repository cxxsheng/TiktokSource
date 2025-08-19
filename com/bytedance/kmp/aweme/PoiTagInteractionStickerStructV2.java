package com.bytedance.kmp.aweme;

import X.C365670EFe;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiTagInteractionStickerStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<PoiTagInteractionStickerStructV2> serializer() {
            return C365670EFe.LIZ;
        }
    }

    public PoiTagInteractionStickerStructV2() {
        this.LIZ = null;
    }

    public PoiTagInteractionStickerStructV2(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365670EFe.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
