package com.ss.android.ugc.aweme.miniapp.bdp.service.openfence;

import X.C476960IgN;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.netapi.apt.commonBasic.service.AbsAboutRequester;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpDevelopInterceptor implements BdpOpenInterceptor {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor
    public final boolean LIZ(BdpOpenInterceptorChain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        BdpLogger.i("BdpDevelopInterceptor", "onIntercept");
        ILocalTestDepend localTestDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getLocalTestDepend();
        if (localTestDepend != null && localTestDepend.getSkipEnterPermissionCheck()) {
            BdpLogger.d("BdpDevelopInterceptor", "local test, skip permission check");
            return false;
        }
        SchemaInfo schemaInfo = chain.LIZLLL;
        if (schemaInfo.getVersionType() != SchemaInfo.VersionType.current && schemaInfo.getVersionType() != SchemaInfo.VersionType.gray) {
            AbsAboutRequester absAboutRequester = new AbsAboutRequester();
            String appId = schemaInfo.getAppId();
            String deviceId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getDeviceId(schemaInfo.getAppId());
            Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
            C476960IgN c476960IgN = new C476960IgN(appId, deviceId);
            c476960IgN.LIZJ = schemaInfo.getDevToken();
            absAboutRequester.LIZJ(c476960IgN).map(new ALambdaS611S0200000_35(chain, schemaInfo, 27)).start();
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("versionType = ");
        sb.append(schemaInfo.getVersionType());
        sb.append(", do not intercept");
        BdpLogger.i("BdpDevelopInterceptor", StringBuilderCache.release(sb));
        return false;
    }
}
