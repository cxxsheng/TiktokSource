package com.bytedance.kmp.aweme;

import X.C0EH5;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LabelDataMapV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final LabelDataV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<LabelDataMapV2> serializer() {
            return C0EH5.LIZ;
        }
    }

    public LabelDataMapV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LabelDataMapV2(int i, String str, LabelDataV2 labelDataV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EH5.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = labelDataV2;
        }
    }
}
