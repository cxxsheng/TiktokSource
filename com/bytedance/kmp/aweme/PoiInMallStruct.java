package com.bytedance.kmp.aweme;

import X.C365690EFg;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiInMallStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<PoiInMallStruct> serializer() {
            return C365690EFg.LIZ;
        }
    }

    public PoiInMallStruct() {
        this.LIZ = null;
    }

    public PoiInMallStruct(int i, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365690EFg.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
    }
}
