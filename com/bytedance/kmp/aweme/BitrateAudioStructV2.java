package com.bytedance.kmp.aweme;

import X.C958280aw3;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class BitrateAudioStructV2 {
    public static final Companion Companion = new Companion();
    public final BitrateMetaStructV2 LIZ;
    public final Long LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<BitrateAudioStructV2> serializer() {
            return C958280aw3.LIZ;
        }
    }

    public BitrateAudioStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public BitrateAudioStructV2(int i, BitrateMetaStructV2 bitrateMetaStructV2, Long l, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958280aw3.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bitrateMetaStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
    }
}
