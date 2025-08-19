package com.bytedance.kmp.aweme;

import X.C366950EKc;
import X.C366960EKd;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FeedCardSwiperBackground {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C366960EKd.LIZ)};
    public final List<FeedCardSwiperBackgroundItem> LIZ;

    public static final class Companion {
        public final KSerializer<FeedCardSwiperBackground> serializer() {
            return C366950EKc.LIZ;
        }
    }

    public FeedCardSwiperBackground() {
        this.LIZ = null;
    }

    public FeedCardSwiperBackground(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366950EKc.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
