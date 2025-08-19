package com.bytedance.kmp.aweme;

import X.C365940EGf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiSearchTagV2Struct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<PoiSearchTagV2Struct> serializer() {
            return C365940EGf.LIZ;
        }
    }

    public PoiSearchTagV2Struct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public PoiSearchTagV2Struct(int i, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365940EGf.LIZIZ);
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
