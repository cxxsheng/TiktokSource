package com.bytedance.kmp.live.bean.live_tab.skylight;

import X.C372430EcA;
import X.C375000EgJ;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveTabFeedResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C375000EgJ.LIZ)};
    public final List<FeedItem> LIZ;

    public static final class Companion {
        public final KSerializer<LiveTabFeedResponse> serializer() {
            return C372430EcA.LIZ;
        }
    }

    public LiveTabFeedResponse() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LiveTabFeedResponse(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372430EcA.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
