package com.bytedance.kmp.aweme;

import X.C0ED2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ChannelGuide {
    public static final Companion Companion = new Companion();
    public final SkylightCapsule LIZ;
    public final BottomBar LIZIZ;

    public static final class Companion {
        public final KSerializer<ChannelGuide> serializer() {
            return C0ED2.LIZ;
        }
    }

    public ChannelGuide() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ChannelGuide(int i, SkylightCapsule skylightCapsule, BottomBar bottomBar) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ED2.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = skylightCapsule;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bottomBar;
        }
    }
}
