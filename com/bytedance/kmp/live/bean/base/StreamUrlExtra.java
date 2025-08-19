package com.bytedance.kmp.live.bean.base;

import X.C372760Ech;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class StreamUrlExtra {
    public static final Companion Companion = new Companion();
    public final int LIZ;
    public final int LIZIZ;

    public static final class Companion {
        public final KSerializer<StreamUrlExtra> serializer() {
            return C372760Ech.LIZ;
        }
    }

    public StreamUrlExtra() {
        this.LIZ = 640;
        this.LIZIZ = 360;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public StreamUrlExtra(int i, int i2, int i3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372760Ech.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? 640 : i2;
        if ((i & 2) == 0) {
            this.LIZIZ = 360;
        } else {
            this.LIZIZ = i3;
        }
    }
}
