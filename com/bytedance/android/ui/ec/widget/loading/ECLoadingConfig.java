package com.bytedance.android.ui.ec.widget.loading;

/* loaded from: classes52.dex */
public final class ECLoadingConfig {
    public static final ECLoadingConfig INSTANCE = new ECLoadingConfig();
    public static volatile boolean LIZ;

    public final boolean isDecided() {
        return LIZ;
    }

    public final void decideUsePersistentCache(boolean z) {
        if (LIZ) {
            return;
        }
        LIZ = true;
    }
}
