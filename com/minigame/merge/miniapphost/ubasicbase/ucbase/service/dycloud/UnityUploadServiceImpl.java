package com.minigame.merge.miniapphost.ubasicbase.ucbase.service.dycloud;

import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.minigame.merge.miniapp.net.impl.CpRequestDebugger;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.service.netconfig.AppbrandNetConfigService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class UnityUploadServiceImpl {
    public static UnityUploadServiceImpl LIZLLL;
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public final BdpRequestType LIZIZ() {
        CpRequestDebugger cpRequestDebugger = CpRequestDebugger.LIZ;
        if (CpRequestDebugger.LJI()) {
            return BdpRequestType.HOST;
        }
        BdpRequestType tTRequestType = ((AppbrandNetConfigService) BdpManager.getInst().getService(AppbrandNetConfigService.class)).getTTRequestType(this.LIZ.getApplicationContext(), this.LIZ.getAppInfo().getAppId());
        Intrinsics.checkNotNullExpressionValue(tTRequestType, "getInst().getService(App…ntext.appInfo.getAppId())");
        return tTRequestType;
    }

    public UnityUploadServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = "UnityUploadServiceImpl";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 149));
    }

    public final boolean LIZ(CpUploadService.UploadTask uploadTask) {
        AppConfig appConfigCache;
        if (!uploadTask.getExtraParams().isDeveloperRequest() || (appConfigCache = ((PkgSources) this.LIZ.getService(PkgSources.class)).getAppConfigCache()) == null || !appConfigCache.getCookieConfigEnableStore()) {
            return false;
        }
        return true;
    }
}
