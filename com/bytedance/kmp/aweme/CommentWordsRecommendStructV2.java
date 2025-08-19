package com.bytedance.kmp.aweme;

import X.C0EEE;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class CommentWordsRecommendStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(StringSerializer.INSTANCE)};
    public final List<String> LIZ;

    public static final class Companion {
        public final KSerializer<CommentWordsRecommendStructV2> serializer() {
            return C0EEE.LIZ;
        }
    }

    public CommentWordsRecommendStructV2() {
        this.LIZ = null;
    }

    public CommentWordsRecommendStructV2(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEE.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
