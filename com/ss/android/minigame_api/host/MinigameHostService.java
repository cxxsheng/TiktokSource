package com.ss.android.minigame_api.host;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.minigame_api.plugin.InitBuilder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class MinigameHostService implements IMinigameHost {
    public static final MinigameHostService INSTANCE = new MinigameHostService();
    public static IMinigameHost impl;

    @Override // com.ss.android.minigame_api.host.IMinigameHost
    public InitBuilder getMinigameCommonService() {
        IMinigameHost iMinigameHost = impl;
        if (iMinigameHost != null) {
            return iMinigameHost.getMinigameCommonService();
        }
        return InitBuilder.INSTANCE;
    }

    @Override // com.ss.android.minigame_api.host.IMinigameHost
    public boolean isMiraOptOpen() {
        IMinigameHost iMinigameHost = impl;
        if (iMinigameHost != null) {
            return iMinigameHost.isMiraOptOpen();
        }
        return false;
    }

    static {
        if (impl == null) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.minigamelite.MinigameliteHostImpl").newInstance();
                if (objNewInstance instanceof IMinigameHost) {
                    impl = (IMinigameHost) objNewInstance;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.min14.hos.MinigameHostService", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.minigame_api.host.IMinigameHost
    public String getPluginSoDir(String packageName) {
        String pluginSoDir;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        IMinigameHost iMinigameHost = impl;
        if (iMinigameHost == null || (pluginSoDir = iMinigameHost.getPluginSoDir(packageName)) == null) {
            return "";
        }
        return pluginSoDir;
    }
}
