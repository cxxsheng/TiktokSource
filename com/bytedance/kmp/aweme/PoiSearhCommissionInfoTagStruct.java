package com.bytedance.kmp.aweme;

import X.C0EH1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiSearhCommissionInfoTagStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<PoiSearhCommissionInfoTagStruct> serializer() {
            return C0EH1.LIZ;
        }
    }

    public PoiSearhCommissionInfoTagStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public PoiSearhCommissionInfoTagStruct(int i, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EH1.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
    }
}
