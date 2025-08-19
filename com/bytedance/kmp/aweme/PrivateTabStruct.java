package com.bytedance.kmp.aweme;

import X.C0EJY;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PrivateTabStruct {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<PrivateTabStruct> serializer() {
            return C0EJY.LIZ;
        }
    }

    public PrivateTabStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public PrivateTabStruct(int i, Boolean bool, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJY.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
