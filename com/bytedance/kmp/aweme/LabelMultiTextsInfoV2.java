package com.bytedance.kmp.aweme;

import X.C365750EFm;
import X.C365760EFn;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LabelMultiTextsInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C365760EFn.LIZ), null};
    public final List<LabelTextInfoV2> LIZ;
    public final LabelMultiTextsStyleV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<LabelMultiTextsInfoV2> serializer() {
            return C365750EFm.LIZ;
        }
    }

    public LabelMultiTextsInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LabelMultiTextsInfoV2(int i, List list, LabelMultiTextsStyleV2 labelMultiTextsStyleV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365750EFm.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = labelMultiTextsStyleV2;
        }
    }
}
