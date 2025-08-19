package com.bytedance.kmp.aweme;

import X.C368550EQg;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SpuActivityStruct {
    public static final Companion Companion = new Companion();
    public final SecKillStruct LIZ;

    public static final class Companion {
        public final KSerializer<SpuActivityStruct> serializer() {
            return C368550EQg.LIZ;
        }
    }

    public SpuActivityStruct() {
        this.LIZ = null;
    }

    public SpuActivityStruct(int i, SecKillStruct secKillStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368550EQg.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = secKillStruct;
        }
    }
}
