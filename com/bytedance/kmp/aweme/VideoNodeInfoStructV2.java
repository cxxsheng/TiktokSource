package com.bytedance.kmp.aweme;

import X.C0EC4;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VideoNodeInfoStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Long LIZIZ;

    public static final class Companion {
        public final KSerializer<VideoNodeInfoStructV2> serializer() {
            return C0EC4.LIZ;
        }
    }

    public VideoNodeInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public VideoNodeInfoStructV2(int i, Integer num, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EC4.LIZIZ);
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
    }
}
