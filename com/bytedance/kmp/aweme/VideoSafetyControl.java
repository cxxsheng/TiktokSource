package com.bytedance.kmp.aweme;

import X.C364950ECk;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VideoSafetyControl {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<VideoSafetyControl> serializer() {
            return C364950ECk.LIZ;
        }
    }

    public VideoSafetyControl() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public VideoSafetyControl(int i, Boolean bool, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364950ECk.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
