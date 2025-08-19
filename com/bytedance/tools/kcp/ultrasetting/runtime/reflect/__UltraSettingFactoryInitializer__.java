package com.bytedance.tools.kcp.ultrasetting.runtime.reflect;

import X.C21095317a8;
import X.C669110Q6g;
import X.C923270a1a;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;

/* loaded from: classes39.dex */
public final class __UltraSettingFactoryInitializer__ {
    public static final __UltraSettingFactoryInitializer__ INSTANCE = new __UltraSettingFactoryInitializer__();

    @JvmStatic
    public static final void init() {
        if (!C21095317a8.LIZ) {
            ConcurrentHashMap<String, C669110Q6g> concurrentHashMap = UltraSettingsManager.LIZ;
            UltraSettingsManager.LIZIZ = new C923270a1a();
            C21095317a8.LIZ = true;
        }
    }
}
