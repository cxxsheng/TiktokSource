package com.bytedance.kmp.aweme;

import X.C364550EAw;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ReviewStruct {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<ReviewStruct> serializer() {
            return C364550EAw.LIZ;
        }
    }

    public ReviewStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public ReviewStruct(int i, Boolean bool, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364550EAw.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
    }
}
