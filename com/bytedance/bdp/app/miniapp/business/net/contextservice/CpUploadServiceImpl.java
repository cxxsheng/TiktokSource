package com.bytedance.bdp.app.miniapp.business.net.contextservice;

import com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieJar;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestDebugger;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.upload.BdpUploadRequest;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.service.netconfig.AppbrandNetConfigService;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS171S1200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CpUploadServiceImpl extends CpUploadService {
    public final String TAG;
    public final Lazy a;
    public final Lazy b;

    public final PathService getMPathService() {
        return (PathService) this.a.getValue();
    }

    public final RemoteDebugManager getMRemoteDebugManager() {
        return (RemoteDebugManager) this.b.getValue();
    }

    public final BdpRequestType buildRequestType() {
        int netLib = CpRequestDebugger.INSTANCE.getNetLib();
        if (netLib != 0) {
            if (netLib != 1) {
                if (netLib != 2) {
                    BdpRequestType tTRequestType = ((AppbrandNetConfigService) BdpManager.getInst().getService(AppbrandNetConfigService.class)).getTTRequestType(getAppContext().getApplicationContext(), getAppContext().getAppInfo().getAppId());
                    Intrinsics.checkNotNullExpressionValue(tTRequestType, "getInst().getService(App…ntext.appInfo.getAppId())");
                    return tTRequestType;
                }
                return BdpRequestType.OK;
            }
            return BdpRequestType.PURETTNET;
        }
        return BdpRequestType.HOST;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpUploadServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "CpUploadServiceImpl";
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(appContext, 29));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(appContext, 30));
    }

    public final boolean LIZ(CpUploadService.UploadTask uploadTask) {
        AppConfig appConfigCache;
        if (!uploadTask.getExtraParams().isDeveloperRequest() || (appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache()) == null || !appConfigCache.getCookieConfigEnableStore()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0298  */
    @Override // com.bytedance.bdp.appbase.request.contextservice.CpUploadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int uploadFile(final com.bytedance.bdp.appbase.request.contextservice.CpUploadService.UploadTask r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.net.contextservice.CpUploadServiceImpl.uploadFile(com.bytedance.bdp.appbase.request.contextservice.CpUploadService$UploadTask):int");
    }

    @Override // com.bytedance.bdp.appbase.request.contextservice.CpUploadService
    public void operateTask(int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "abort")) {
            BdpNetworkManager.Companion.with(getAppContext().getApplicationContext()).cancelUpload(i);
        }
    }

    public final void verifyUploadFile(BdpAppContext bdpAppContext, CpUploadService.UploadTask uploadTask, String str) {
        if (!uploadTask.getExtraParams().isDeveloperRequest()) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS171S1200000_47(str, bdpAppContext, uploadTask, 1));
    }

    public final void updateDomainCookies(CpUploadService.UploadTask uploadTask, BdpUploadRequest bdpUploadRequest, BdpNetResponse bdpNetResponse) {
        MiniAppCookieJar miniAppCookieJarWith;
        BdpRequestType libType = bdpNetResponse.getLibType();
        String url = bdpUploadRequest.getUrl();
        if (CpRequestDebugger.INSTANCE.isGlobalAddHostDomainCookie() || (libType == BdpRequestType.HOST && NetBus.isWhiteUrl(url))) {
            HostProcessBridge.updateDomainCookie(bdpUploadRequest.getUrl(), bdpNetResponse.getHeaders().getSetCookies());
        }
        bdpNetResponse.getLibType();
        bdpUploadRequest.getUrl();
        if (LIZ(uploadTask) && (miniAppCookieJarWith = MiniAppCookieJar.Companion.with(getAppContext())) != null) {
            miniAppCookieJarWith.LIZLLL(null, bdpUploadRequest.getUrl(), bdpNetResponse.getHeaders().getSetCookies());
        }
    }
}
