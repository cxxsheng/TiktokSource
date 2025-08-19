package com.bytedance.kmp.play_feedback.model;

import X.C0E80;
import X.C367320ELn;
import com.bytedance.kmp.aweme.AwemeStructV2;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VideoHistoryResp {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C0E80.LIZ)};
    public final List<AwemeStructV2> LIZ;

    public static final class Companion {
        public final KSerializer<VideoHistoryResp> serializer() {
            return C367320ELn.LIZ;
        }
    }

    public VideoHistoryResp() {
    }

    public VideoHistoryResp(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367320ELn.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
