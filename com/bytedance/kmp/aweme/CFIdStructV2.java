package com.bytedance.kmp.aweme;

import X.C0EBG;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CFIdStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public static final class Companion {
        public final KSerializer<CFIdStructV2> serializer() {
            return C0EBG.LIZ;
        }
    }

    public CFIdStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public CFIdStructV2(int i, Integer num, Integer num2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EBG.LIZIZ);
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
