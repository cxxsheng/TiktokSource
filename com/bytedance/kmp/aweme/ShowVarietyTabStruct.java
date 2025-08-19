package com.bytedance.kmp.aweme;

import X.C0EG9;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ShowVarietyTabStruct {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Long LIZIZ;

    public static final class Companion {
        public final KSerializer<ShowVarietyTabStruct> serializer() {
            return C0EG9.LIZ;
        }
    }

    public ShowVarietyTabStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ShowVarietyTabStruct(int i, Boolean bool, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EG9.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
    }
}
