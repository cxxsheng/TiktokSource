package com.ss.android.ugc.aweme.minigamelite;

import X.C1271920j5v;
import X.C19KB;
import X.C1HKG;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.minigame_api.host.IMinigameHost;
import com.ss.android.minigame_api.plugin.InitBuilder;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MinigameliteHostImpl implements IMinigameHost {
    public static final C1HKG Companion = new Object() { // from class: X.1HKG
    };

    @Override // com.ss.android.minigame_api.host.IMinigameHost
    public String getPluginSoDir(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return "";
    }

    @Override // com.ss.android.minigame_api.host.IMinigameHost
    public boolean isMiraOptOpen() {
        return C19KB.LIZ;
    }

    @Override // com.ss.android.minigame_api.host.IMinigameHost
    public InitBuilder getMinigameCommonService() {
        InitBuilder initBuilder = InitBuilder.INSTANCE;
        initBuilder.setMAid(String.valueOf(C1271920j5v.LIZ));
        initBuilder.setMAppName("Douyin");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        initBuilder.setMApplication((Application) applicationContext);
        initBuilder.setMChannel(appContextManager.getChannel());
        initBuilder.setMVersionCode(String.valueOf(appContextManager.getVersionCode()));
        initBuilder.setMUpdateVerisonCode(String.valueOf(appContextManager.getUpdateVersionCode()));
        initBuilder.setMIsDebug(false);
        initBuilder.setMPluginVersionCode("");
        initBuilder.setMMonitorDepend(MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend());
        initBuilder.setMINetWorkDepend(MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getNetWorkDepend());
        initBuilder.setMBaseLibDepend(MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend());
        initBuilder.setMRouterDepend(MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend());
        return initBuilder;
    }
}
