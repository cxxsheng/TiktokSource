package com.bytedance.kmp.aweme;

import X.C0EKB;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class UserEmotionProfile {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final EmotionTemplateStruct LIZIZ;
    public final Integer LIZJ;

    public static final class Companion {
        public final KSerializer<UserEmotionProfile> serializer() {
            return C0EKB.LIZ;
        }
    }

    public UserEmotionProfile() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public UserEmotionProfile(int i, String str, EmotionTemplateStruct emotionTemplateStruct, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EKB.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = emotionTemplateStruct;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
    }
}
