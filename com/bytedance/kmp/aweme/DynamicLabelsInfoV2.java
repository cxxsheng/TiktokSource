package com.bytedance.kmp.aweme;

import X.C0EH4;
import X.C365500EEn;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class DynamicLabelsInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C0EH4.LIZ), null};
    public final List<StaticLabelInfoV2> LIZ;
    public final AnimationConfigV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<DynamicLabelsInfoV2> serializer() {
            return C365500EEn.LIZ;
        }
    }

    public DynamicLabelsInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public DynamicLabelsInfoV2(int i, List list, AnimationConfigV2 animationConfigV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365500EEn.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = animationConfigV2;
        }
    }
}
