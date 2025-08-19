package com.bytedance.kmp.live.bean.base;

import X.C371380EaT;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class LiveResponseExtra {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        public final KSerializer<LiveResponseExtra> serializer() {
            return C371380EaT.LIZ;
        }
    }

    public LiveResponseExtra() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LiveResponseExtra(int i) {
    }
}
