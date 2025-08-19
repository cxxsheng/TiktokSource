package com.bytedance.kmp.aweme;

import X.C0EKA;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EmotionTemplateStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Long LIZIZ;
    public final EmotionDisplayStruct LIZJ;

    public static final class Companion {
        public final KSerializer<EmotionTemplateStruct> serializer() {
            return C0EKA.LIZ;
        }
    }

    public EmotionTemplateStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public EmotionTemplateStruct(int i, String str, Long l, EmotionDisplayStruct emotionDisplayStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EKA.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = emotionDisplayStruct;
        }
    }
}
