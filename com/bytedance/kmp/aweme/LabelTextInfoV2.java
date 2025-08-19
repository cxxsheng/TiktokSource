package com.bytedance.kmp.aweme;

import X.C365760EFn;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LabelTextInfoV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final LabelTextStyleV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<LabelTextInfoV2> serializer() {
            return C365760EFn.LIZ;
        }
    }

    public LabelTextInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LabelTextInfoV2(int i, String str, LabelTextStyleV2 labelTextStyleV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365760EFn.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = labelTextStyleV2;
        }
    }
}
