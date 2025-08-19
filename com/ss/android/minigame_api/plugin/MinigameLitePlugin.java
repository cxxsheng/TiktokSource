package com.ss.android.minigame_api.plugin;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.minigame_api.host.HostDependInterface;
import com.ss.android.minigame_api.plugin.PluginDependInterface;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MinigameLitePlugin implements PluginDependInterface {
    public static final MinigameLitePlugin INSTANCE = new MinigameLitePlugin();
    public static PluginDependInterface impl;

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public void destorySession() {
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            pluginDependInterface.destorySession();
        }
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public List<String> getMinigameVersions() {
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            return pluginDependInterface.getMinigameVersions();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public List<PkgInfo> getPkgList() {
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            return pluginDependInterface.getPkgList();
        }
        return new ArrayList();
    }

    static {
        if (impl == null) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.minigamelite.MinigameDependImpl").newInstance();
                if (objNewInstance instanceof PluginDependInterface) {
                    impl = (PluginDependInterface) objNewInstance;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.min14.plu.MinigameLitePlugin", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public void destroyGameManagerInstance(String str) {
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            pluginDependInterface.destroyGameManagerInstance(str);
        }
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public void setMiniGameScanHandler(PluginDependInterface.MiniGameScannerCallback miniGameScannerCallback) {
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            pluginDependInterface.setMiniGameScanHandler(miniGameScannerCallback);
        }
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public PluginDependInterface.IMiniGameActivityManager createGameManagerInstance(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            return pluginDependInterface.createGameManagerInstance(tag);
        }
        return null;
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public PluginDependInterface.ISimpleMiniGameResManager createSimpleMiniGameManagerInstance(ContextWrapper context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            return pluginDependInterface.createSimpleMiniGameManagerInstance(context);
        }
        return null;
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public void startScanActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            pluginDependInterface.startScanActivity(context);
        }
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public void updatePkgList(List<PkgInfo> pkglist) {
        Intrinsics.checkNotNullParameter(pkglist, "pkglist");
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            pluginDependInterface.updatePkgList(pkglist);
        }
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public synchronized void initHostService(HostDependInterface hostDepend) {
        Intrinsics.checkNotNullParameter(hostDepend, "hostDepend");
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            pluginDependInterface.initHostService(hostDepend);
        }
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public synchronized void initMinigame(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            pluginDependInterface.initMinigame(application);
        }
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public synchronized boolean isSDKSupport(Context context) {
        boolean zIsSDKSupport;
        Intrinsics.checkNotNullParameter(context, "context");
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            zIsSDKSupport = pluginDependInterface.isSDKSupport(context);
        } else {
            zIsSDKSupport = false;
        }
        return zIsSDKSupport;
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public void createSession(List<String> idsList, int i) {
        Intrinsics.checkNotNullParameter(idsList, "idsList");
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            pluginDependInterface.createSession(idsList, i);
        }
    }

    @Override // com.ss.android.minigame_api.plugin.PluginDependInterface
    public void preloadGame(String str, int i, PackageDownloadCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        PluginDependInterface pluginDependInterface = impl;
        if (pluginDependInterface != null) {
            pluginDependInterface.preloadGame(str, i, callback);
        }
    }
}
