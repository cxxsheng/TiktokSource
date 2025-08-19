package com.bytedance.bdp.bdpbase.helper;

import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.BdpPluginAdapterService;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpClassLoadHelper {
    public static final BdpClassLoadHelper INSTANCE = new BdpClassLoadHelper();

    public final Class<?> loadClass(String moduleName, String className) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(className, "className");
        Class<?> clsLoadClass = ((BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class)).loadClass(moduleName, className);
        if (clsLoadClass == null) {
            try {
                clsLoadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(className);
                return clsLoadClass;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.bdp.h.bdp65", "locla", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return clsLoadClass;
    }

    public final Class<?> loadPluginClass(String pluginName, String className) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        Intrinsics.checkNotNullParameter(className, "className");
        Class<?> clsLoadPluginClass = ((BdpPluginAdapterService) BdpManager.getInst().getService(BdpPluginService.class)).loadPluginClass(pluginName, className);
        if (clsLoadPluginClass == null) {
            try {
                clsLoadPluginClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(className);
                return clsLoadPluginClass;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.bdp.h.bdp65", "loplucla", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return clsLoadPluginClass;
    }
}
