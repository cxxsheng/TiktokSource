package com.ss.android.ugc.aweme.video.simplayer;

/* loaded from: classes36.dex */
public class PlayerCreateConfig {
    public static final Companion Companion = new Companion();
    public boolean LIZ = true;

    public static final class Builder {
        public final PlayerCreateConfig LIZ = new PlayerCreateConfig();

        public final PlayerCreateConfig build() {
            return this.LIZ;
        }

        public final Builder isUseSuperResolution(boolean z) {
            this.LIZ.LIZ = z;
            return this;
        }
    }

    public static final class Companion {
        public final PlayerCreateConfig generateDefaultConfig() {
            return new PlayerCreateConfig();
        }
    }
}
