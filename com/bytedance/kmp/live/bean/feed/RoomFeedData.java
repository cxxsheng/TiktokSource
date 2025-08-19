package com.bytedance.kmp.live.bean.feed;

import X.C384730Ew0;
import com.bytedance.kmp.live.bean.LabelInfo;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RoomFeedData {
    public static final Companion Companion = new Companion();
    public final LabelInfo LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<RoomFeedData> serializer() {
            return C384730Ew0.LIZ;
        }
    }

    public RoomFeedData() {
        this.LIZIZ = "";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public RoomFeedData(int i, LabelInfo labelInfo, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C384730Ew0.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? null : labelInfo;
        if ((i & 2) == 0) {
            this.LIZIZ = "";
        } else {
            this.LIZIZ = str;
        }
    }
}
