package com.bytedance.kmp.aweme;

import X.C366130EGy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class NewStoryIdStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public static final class Companion {
        public final KSerializer<NewStoryIdStructV2> serializer() {
            return C366130EGy.LIZ;
        }
    }

    public NewStoryIdStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public NewStoryIdStructV2(int i, Integer num, Integer num2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366130EGy.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
    }
}
