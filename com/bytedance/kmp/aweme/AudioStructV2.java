package com.bytedance.kmp.aweme;

import X.C0EAS;
import X.C365300EDt;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AudioStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, new ArrayListSerializer(C365300EDt.LIZ), null, null};
    public final EnhancedAudioStructV2 LIZ;
    public final List<OriginalSoundStructV2> LIZIZ;
    public final Boolean LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<AudioStructV2> serializer() {
            return C0EAS.LIZ;
        }
    }

    public AudioStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public AudioStructV2(int i, EnhancedAudioStructV2 enhancedAudioStructV2, List list, Boolean bool, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EAS.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = enhancedAudioStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
    }
}
