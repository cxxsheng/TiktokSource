package com.bytedance.kmp.aweme;

import X.C0EC6;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CfEdit {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<CfEdit> serializer() {
            return C0EC6.LIZ;
        }
    }

    public CfEdit() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public CfEdit(int i, Integer num, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EC6.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
    }
}
