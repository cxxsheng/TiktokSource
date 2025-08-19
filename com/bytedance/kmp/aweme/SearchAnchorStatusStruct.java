package com.bytedance.kmp.aweme;

import X.C367630EMs;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchAnchorStatusStruct {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public static final class Companion {
        public final KSerializer<SearchAnchorStatusStruct> serializer() {
            return C367630EMs.LIZ;
        }
    }

    public SearchAnchorStatusStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public SearchAnchorStatusStruct(int i, Integer num, Integer num2, Integer num3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367630EMs.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num3;
        }
    }
}
