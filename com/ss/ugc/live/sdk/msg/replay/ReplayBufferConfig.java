package com.ss.ugc.live.sdk.msg.replay;

/* loaded from: classes27.dex */
public final class ReplayBufferConfig {
    public static final Companion LIZIZ = new Companion();
    public final int LIZ;

    public static final class Companion {
        public final ReplayBufferConfig withSizeLimit(int i) {
            return new ReplayBufferConfig(i);
        }
    }

    public ReplayBufferConfig(int i) {
        this.LIZ = i;
    }
}
