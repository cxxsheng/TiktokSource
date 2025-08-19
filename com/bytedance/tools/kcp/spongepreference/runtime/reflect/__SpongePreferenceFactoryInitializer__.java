package com.bytedance.tools.kcp.spongepreference.runtime.reflect;

import com.bytedance.android.live.revenue.RevenueInitializer;
import kotlin.jvm.JvmStatic;

/* loaded from: classes39.dex */
public final class __SpongePreferenceFactoryInitializer__ {
    public static final __SpongePreferenceFactoryInitializer__ INSTANCE = new __SpongePreferenceFactoryInitializer__();

    @JvmStatic
    public static final void init() {
        RevenueInitializer.INSTANCE.ensureInitialized();
    }
}
