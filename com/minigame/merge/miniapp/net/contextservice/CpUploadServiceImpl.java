package com.minigame.merge.miniapp.net.contextservice;

import X.C1C4L;
import X.C485620IuL;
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
import com.minigame.merge.miniapp.net.cookie.MiniAppCookieJar;
import com.minigame.merge.miniapp.net.impl.CpRequestDebugger;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.service.netconfig.AppbrandNetConfigService;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.net.NetBus;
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
        CpRequestDebugger cpRequestDebugger = CpRequestDebugger.LIZ;
        if (CpRequestDebugger.LJI()) {
            return BdpRequestType.HOST;
        }
        BdpRequestType tTRequestType = ((AppbrandNetConfigService) BdpManager.getInst().getService(AppbrandNetConfigService.class)).getTTRequestType(getAppContext().getApplicationContext(), getAppContext().getAppInfo().getAppId());
        Intrinsics.checkNotNullExpressionValue(tTRequestType, "getInst().getService(App…ntext.appInfo.getAppId())");
        return tTRequestType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpUploadServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "CpUploadServiceImpl";
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(appContext, 140));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(appContext, 141));
    }

    public final boolean LIZ(CpUploadService.UploadTask uploadTask) {
        AppConfig appConfigCache;
        if (!uploadTask.getExtraParams().isDeveloperRequest() || (appConfigCache = ((PkgSources) getAppContext().getService(PkgSources.class)).getAppConfigCache()) == null || !appConfigCache.getCookieConfigEnableStore()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x029a  */
    @Override // com.bytedance.bdp.appbase.request.contextservice.CpUploadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int uploadFile(final com.bytedance.bdp.appbase.request.contextservice.CpUploadService.UploadTask r21) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.net.contextservice.CpUploadServiceImpl.uploadFile(com.bytedance.bdp.appbase.request.contextservice.CpUploadService$UploadTask):int");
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
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS171S1200000_47(str, bdpAppContext, uploadTask, 8));
    }

    public final void updateDomainCookies(CpUploadService.UploadTask uploadTask, BdpUploadRequest bdpUploadRequest, BdpNetResponse bdpNetResponse) {
        MiniAppCookieJar miniAppCookieJarLIZIZ;
        BdpRequestType libType = bdpNetResponse.getLibType();
        String url = bdpUploadRequest.getUrl();
        if (CpRequestDebugger.LJ() || (libType == BdpRequestType.HOST && NetBus.isWhiteUrl(url))) {
            C485620IuL.LIZLLL().updateDomainCookie(bdpUploadRequest.getUrl(), bdpNetResponse.getHeaders().getSetCookies());
        }
        bdpNetResponse.getLibType();
        bdpUploadRequest.getUrl();
        if (LIZ(uploadTask) && (miniAppCookieJarLIZIZ = C1C4L.LIZIZ(getAppContext())) != null) {
            miniAppCookieJarLIZIZ.LIZIZ(bdpUploadRequest.getUrl(), bdpNetResponse.getHeaders().getSetCookies());
        }
    }
}
