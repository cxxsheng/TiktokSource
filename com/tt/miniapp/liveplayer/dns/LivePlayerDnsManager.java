package com.tt.miniapp.liveplayer.dns;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ILivePlayerDns;
import com.tt.miniapp.util.ProcessUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LivePlayerDnsManager {
    public static final Companion Companion = new Companion();
    public static volatile LivePlayerDnsManager instance;
    public ILivePlayerDns mDnsOptimizer;

    public static final class Companion {
        public final LivePlayerDnsManager getInstance() {
            LivePlayerDnsManager livePlayerDnsManager = LivePlayerDnsManager.instance;
            if (livePlayerDnsManager == null) {
                synchronized (this) {
                    livePlayerDnsManager = LivePlayerDnsManager.instance;
                    if (livePlayerDnsManager == null) {
                        livePlayerDnsManager = new LivePlayerDnsManager();
                        LivePlayerDnsManager.instance = livePlayerDnsManager;
                    }
                }
            }
            return livePlayerDnsManager;
        }
    }

    public final boolean hasBind() {
        boolean z;
        synchronized (this) {
            z = false;
            if (ProcessUtils.isBdpProcess()) {
                if (this.mDnsOptimizer != null) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void bindLifeCycle(BdpAppContext appContext, ILivePlayerDns dnsOptimizer) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(dnsOptimizer, "dnsOptimizer");
        synchronized (this) {
            if (this.mDnsOptimizer != null) {
                return;
            }
            this.mDnsOptimizer = dnsOptimizer;
            dnsOptimizer.startOptimize();
            if (ProcessUtils.isBdpProcess()) {
                ((ForeBackgroundService) appContext.getService(ForeBackgroundService.class)).registerForeBackgroundListener(new ForeBackgroundService.ForeBackgroundListener() { // from class: com.tt.miniapp.liveplayer.dns.LivePlayerDnsManager.bindLifeCycle.2
                    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
                    public void onBackground() {
                        ILivePlayerDns iLivePlayerDns = LivePlayerDnsManager.this.mDnsOptimizer;
                        if (iLivePlayerDns != null) {
                            iLivePlayerDns.stopOptimize();
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
                    public void onBackgroundOverLimitTime() {
                        BdpLogger.i("LivePlayerDnsManager", "onBackgroundOverLimitTime");
                    }

                    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
                    public void onForeground() {
                        ILivePlayerDns iLivePlayerDns = LivePlayerDnsManager.this.mDnsOptimizer;
                        if (iLivePlayerDns != null) {
                            iLivePlayerDns.startOptimize();
                        }
                    }
                });
            }
        }
    }
}
