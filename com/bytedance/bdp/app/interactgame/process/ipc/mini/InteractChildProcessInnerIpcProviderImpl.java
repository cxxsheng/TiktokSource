package com.bytedance.bdp.app.interactgame.process.ipc.mini;

import android.app.Application;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlService;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractPreloadManager;
import com.bytedance.bdp.app.interactgame.biz.pay.PayDiamondsService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class InteractChildProcessInnerIpcProviderImpl implements InteractChildProcessInnerIpcProvider {
    @Override // com.bytedance.bdp.app.interactgame.process.ipc.mini.InteractChildProcessInnerIpcProvider
    public void preloadSubProcess() {
        InteractPreloadManager.LIZ();
    }

    @Override // com.bytedance.bdp.app.interactgame.process.ipc.mini.InteractChildProcessInnerIpcProvider
    public void runInInteractProcess(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("run process name:");
        sb.append(ProcessUtil.getCurProcessName(hostApplication));
        sb.append(" params:");
        sb.append(appId);
        BdpLogger.i("InteractChildProcessInnerIpcProviderImpl", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.bdp.app.interactgame.process.ipc.mini.InteractChildProcessInnerIpcProvider
    public void onCertificateComplete(String appId) {
        InteractControlService interactControlService;
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on certificate complete, appId=");
        sb.append(appId);
        BdpLogger.i("InteractChildProcessInnerIpcProviderImpl", StringBuilderCache.release(sb));
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId != null) {
            interactControlService = (InteractControlService) appContextByAppId.getService(InteractControlService.class);
        } else {
            interactControlService = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("app context=");
        sb2.append(appContextByAppId);
        sb2.append(", control service=");
        sb2.append(interactControlService);
        BdpLogger.i("InteractChildProcessInnerIpcProviderImpl", StringBuilderCache.release(sb2));
        if (interactControlService != null) {
            interactControlService.onCertificateComplete();
        }
    }

    @Override // com.bytedance.bdp.app.interactgame.process.ipc.mini.InteractChildProcessInnerIpcProvider
    public void onPayResult(String appId, int i, int i2) {
        PayDiamondsService payDiamondsService;
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on pay result, appId=");
        sb.append(appId);
        sb.append(", payCode=");
        sb.append(i);
        sb.append(", errorCode=");
        sb.append(i2);
        BdpLogger.i("InteractChildProcessInnerIpcProviderImpl", StringBuilderCache.release(sb));
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId != null) {
            payDiamondsService = (PayDiamondsService) appContextByAppId.getService(PayDiamondsService.class);
        } else {
            payDiamondsService = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("app context=");
        sb2.append(appContextByAppId);
        sb2.append(", control service=");
        sb2.append(payDiamondsService);
        BdpLogger.i("InteractChildProcessInnerIpcProviderImpl", StringBuilderCache.release(sb2));
        if (payDiamondsService != null) {
            payDiamondsService.onPayResult(i, i2);
        }
    }
}
