package com.bytedance.kmp.aweme;

import X.C368220EOz;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class VideoUnreadStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE)};
    public final Integer LIZ;
    public final Long LIZIZ;
    public final List<String> LIZJ;

    public static final class Companion {
        public final KSerializer<VideoUnreadStructV2> serializer() {
            return C368220EOz.LIZ;
        }
    }

    public VideoUnreadStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public VideoUnreadStructV2(int i, Integer num, Long l, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368220EOz.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
    }
}
