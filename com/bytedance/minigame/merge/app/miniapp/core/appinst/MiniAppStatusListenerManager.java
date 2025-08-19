package com.bytedance.minigame.merge.app.miniapp.core.appinst;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppStatusListenerManager {
    public static volatile boolean isInit;
    public static final MiniAppStatusListenerManager INSTANCE = new MiniAppStatusListenerManager();
    public static final ConcurrentHashMap<String, BdpAppStatusListener> proxyStatusListenerList = new ConcurrentHashMap<>();
    public static final MiniAppStatusListenerManager$processLifeListener$1 processLifeListener = new ProcessStatusListener() { // from class: com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerManager$processLifeListener$1
        @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
        public void onAlive(ProcessMonitor monitor) {
            Intrinsics.checkNotNullParameter(monitor, "monitor");
        }

        @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
        public void onDied(List<String> lastAppIds, ProcessMonitor monitor) {
            Intrinsics.checkNotNullParameter(lastAppIds, "lastAppIds");
            Intrinsics.checkNotNullParameter(monitor, "monitor");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDied processName:");
            sb.append(monitor.processName);
            BdpLogger.i("MiniAppStatusListenerManager", StringBuilderCache.release(sb));
            for (String str : lastAppIds) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onDied remove appId:");
                sb2.append(str);
                BdpLogger.i("MiniAppStatusListenerManager", StringBuilderCache.release(sb2));
                MiniAppStatusListenerManager.proxyStatusListenerList.remove(str);
            }
        }
    };

    public static /* synthetic */ void getProcessLifeListener$annotations() {
    }

    public static /* synthetic */ void getProxyStatusListenerList$annotations() {
    }

    private final void init() {
        if (isInit) {
            return;
        }
        isInit = true;
        MiniGameLaunchInfoPool.LIZ(processLifeListener);
    }

    public final BdpAppStatusListener createIpcStatusListener(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpLogger.i("MiniAppStatusListenerManager", appId);
        return new MiniAppStatusListenerStub(appId);
    }

    public final BdpAppStatusListener getStatusListener(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        init();
        return proxyStatusListenerList.get(appId);
    }

    public final void monitorAppStatusListener(String appId, BdpAppStatusListener bdpAppStatusListener) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpLogger.i("MiniAppStatusListenerManager", appId);
        init();
        if (bdpAppStatusListener != null) {
            proxyStatusListenerList.put(appId, bdpAppStatusListener);
        }
    }
}
