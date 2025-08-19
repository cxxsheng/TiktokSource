package com.bytedance.kmp.aweme;

import X.C0EG3;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiSearchTagStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<PoiSearchTagStruct> serializer() {
            return C0EG3.LIZ;
        }
    }

    public PoiSearchTagStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public PoiSearchTagStruct(int i, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EG3.LIZIZ);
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
    }
}
