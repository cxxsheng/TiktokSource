package com.bytedance.kmp.aweme;

import X.C0EK9;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EmotionColorStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final GradientColorStruct LIZJ;
    public final GradientColorStruct LIZLLL;

    public static final class Companion {
        public final KSerializer<EmotionColorStruct> serializer() {
            return C0EK9.LIZ;
        }
    }

    public EmotionColorStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public EmotionColorStruct(int i, String str, String str2, GradientColorStruct gradientColorStruct, GradientColorStruct gradientColorStruct2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EK9.LIZIZ);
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
            this.LIZJ = gradientColorStruct;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = gradientColorStruct2;
        }
    }
}
