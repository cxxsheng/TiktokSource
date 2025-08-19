package com.bytedance.kmp.aweme;

import X.C365170EDg;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PublishPlusAlienationV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;

    public static final class Companion {
        public final KSerializer<PublishPlusAlienationV2> serializer() {
            return C365170EDg.LIZ;
        }
    }

    public PublishPlusAlienationV2() {
        this.LIZ = null;
    }

    public PublishPlusAlienationV2(int i, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365170EDg.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
    }
}
