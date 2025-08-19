package com.bytedance.kmp.aweme;

import X.C365740EFl;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LabelMultiTextsStyleV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final int[] LIZIZ;

    public static final class Companion {
        public final KSerializer<LabelMultiTextsStyleV2> serializer() {
            return C365740EFl.LIZ;
        }
    }

    public LabelMultiTextsStyleV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LabelMultiTextsStyleV2(int i, Integer num, int[] iArr) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365740EFl.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = iArr;
        }
    }
}
