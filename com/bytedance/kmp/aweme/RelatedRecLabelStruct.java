package com.bytedance.kmp.aweme;

import X.C364770EBs;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RelatedRecLabelStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<RelatedRecLabelStruct> serializer() {
            return C364770EBs.LIZ;
        }
    }

    public RelatedRecLabelStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public RelatedRecLabelStruct(int i, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364770EBs.LIZIZ);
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
