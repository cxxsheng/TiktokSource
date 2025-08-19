package com.minigame.merge.miniapp.net.contextservice;

import X.C1C4L;
import X.C1C56;
import X.C485620IuL;
import android.net.Uri;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.net.cookie.MiniAppCookieJar;
import com.minigame.merge.miniapp.net.impl.CpRequestDebugger;
import com.minigame.merge.miniapp.net.impl.CpRequestHelper;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.service.netconfig.AppbrandNetConfigService;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.net.NetBus;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class CpDownloadServiceImpl extends CpDownloadService {
    public static final C1C56 Companion = new Object() { // from class: X.1C56
    };
    public static final AtomicInteger d = new AtomicInteger(1);
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    public final FileService getFileService() {
        return (FileService) this.c.getValue();
    }

    public final RemoteDebugManager getMRemoteDebugManager() {
        return (RemoteDebugManager) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpDownloadServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(appContext, 139));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(appContext, 219));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(appContext, 138));
    }

    public final boolean LIZ(CpDownloadService.DownloadTask downloadTask) {
        AppConfig appConfigCache;
        if (!downloadTask.isDeveloperRequest() || (appConfigCache = ((PkgSources) getAppContext().getService(PkgSources.class)).getAppConfigCache()) == null || !appConfigCache.getCookieConfigEnableStore()) {
            return false;
        }
        return true;
    }

    public final BdpRequestType buildRequestType(CpDownloadService.DownloadTask downloadTask) {
        CpRequestDebugger cpRequestDebugger = CpRequestDebugger.LIZ;
        if (CpRequestDebugger.LJI()) {
            return BdpRequestType.HOST;
        }
        Intrinsics.areEqual(downloadTask.getUseDouyinCloud(), Boolean.TRUE);
        if (CpRequestHelper.LJI()) {
            try {
                String host = Uri.parse(downloadTask.getUrl()).getHost();
                if (!CpRequestHelper.LJI() || ((!Intrinsics.areEqual("ttbf80c93d20bb4ac2", getAppContext().getAppInfo().getAppId()) || host == null || !StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "amemv.com", false, 2, (Object) null)) && (!Intrinsics.areEqual("tt6c0d1ab0f335887b", getAppContext().getAppInfo().getAppId()) || host == null || !StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "snssdk.com", false, 2, (Object) null)))) {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
                return BdpRequestType.HOST;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.ne.con8.cpd", "burety", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        BdpRequestType tTRequestType = ((AppbrandNetConfigService) BdpManager.getInst().getService(AppbrandNetConfigService.class)).getTTRequestType(getAppContext().getApplicationContext(), getAppContext().getAppInfo().getAppId());
        Intrinsics.checkNotNullExpressionValue(tTRequestType, "getInst().getService(App…ntext.appInfo.getAppId())");
        return tTRequestType;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b9  */
    @Override // com.bytedance.bdp.appbase.request.contextservice.CpDownloadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int asyncDownload(final com.bytedance.bdp.appbase.request.contextservice.CpDownloadService.DownloadTask r31) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.net.contextservice.CpDownloadServiceImpl.asyncDownload(com.bytedance.bdp.appbase.request.contextservice.CpDownloadService$DownloadTask):int");
    }

    @Override // com.bytedance.bdp.appbase.request.contextservice.CpDownloadService
    public void operateTask(int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "abort")) {
            BdpNetworkManager.Companion.with(getAppContext().getApplicationContext()).cancelDownload(i);
        }
    }

    public final void updateDomainCookies(CpDownloadService.DownloadTask downloadTask, BdpDownloadRequest bdpDownloadRequest, BdpDownloadResponse bdpDownloadResponse) {
        MiniAppCookieJar miniAppCookieJarLIZIZ;
        BdpRequestType libType = bdpDownloadResponse.getLibType();
        String url = bdpDownloadRequest.getUrl();
        if (CpRequestDebugger.LJ() || (libType == BdpRequestType.HOST && NetBus.isWhiteUrl(url))) {
            C485620IuL.LIZLLL().updateDomainCookie(bdpDownloadRequest.getUrl(), bdpDownloadResponse.getHeaders().getSetCookies());
        }
        bdpDownloadResponse.getLibType();
        bdpDownloadRequest.getUrl();
        if (LIZ(downloadTask) && (miniAppCookieJarLIZIZ = C1C4L.LIZIZ(getAppContext())) != null) {
            miniAppCookieJarLIZIZ.LIZIZ(bdpDownloadRequest.getUrl(), bdpDownloadResponse.getHeaders().getSetCookies());
        }
    }
}
