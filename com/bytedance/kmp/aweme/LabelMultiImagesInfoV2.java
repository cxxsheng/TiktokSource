package com.bytedance.kmp.aweme;

import X.C0EDG;
import X.C365000ECp;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LabelMultiImagesInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C365000ECp.LIZ), null};
    public final List<LabelImageInfoV2> LIZ;
    public final MultiImagesStyleV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<LabelMultiImagesInfoV2> serializer() {
            return C0EDG.LIZ;
        }
    }

    public LabelMultiImagesInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LabelMultiImagesInfoV2(int i, List list, MultiImagesStyleV2 multiImagesStyleV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EDG.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = multiImagesStyleV2;
        }
    }
}
