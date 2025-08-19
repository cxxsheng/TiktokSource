package com.bytedance.kmp.aweme;

import X.C0EGS;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LifeVideoText {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Boolean LIZIZ;

    public static final class Companion {
        public final KSerializer<LifeVideoText> serializer() {
            return C0EGS.LIZ;
        }
    }

    public LifeVideoText() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LifeVideoText(int i, Boolean bool, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EGS.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
    }
}
