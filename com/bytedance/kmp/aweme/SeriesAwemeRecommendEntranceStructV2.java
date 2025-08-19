package com.bytedance.kmp.aweme;

import X.C366820EJp;
import X.C366830EJq;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesAwemeRecommendEntranceStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C366830EJq.LIZ)};
    public final List<RecommendEntranceStructV2> LIZ;

    public static final class Companion {
        public final KSerializer<SeriesAwemeRecommendEntranceStructV2> serializer() {
            return C366820EJp.LIZ;
        }
    }

    public SeriesAwemeRecommendEntranceStructV2() {
        this.LIZ = null;
    }

    public SeriesAwemeRecommendEntranceStructV2(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366820EJp.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
