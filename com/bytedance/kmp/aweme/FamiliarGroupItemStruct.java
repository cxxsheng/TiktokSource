package com.bytedance.kmp.aweme;

import X.C365140EDd;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FamiliarGroupItemStruct {
    public static final Companion Companion = new Companion();
    public final AwemeStructV2 LIZ;

    public static final class Companion {
        public final KSerializer<FamiliarGroupItemStruct> serializer() {
            return C365140EDd.LIZ;
        }
    }

    public FamiliarGroupItemStruct() {
        this.LIZ = null;
    }

    public FamiliarGroupItemStruct(int i, AwemeStructV2 awemeStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365140EDd.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = awemeStructV2;
        }
    }
}
