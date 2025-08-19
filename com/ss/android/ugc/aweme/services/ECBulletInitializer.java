package com.ss.android.ugc.aweme.services;

import X.C1532120prb;
import X.C1532150pre;
import android.app.Application;
import android.content.Context;
import com.bytedance.android.ec.host.api.bullet.HostBulletBuilder;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.resourceloaderx.GeckoXResourceLoadStrategy;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ECBulletInitializer {
    public static final ECBulletInitializer INSTANCE = new ECBulletInitializer();

    public final void init() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        HostBulletBuilder hostBulletBuilder = HostBulletBuilder.INSTANCE;
        hostBulletBuilder.setBridgesProvider(AFLambdaS383S0000000_25.get$arr$(529));
        hostBulletBuilder.setDebuggable(Boolean.FALSE);
        hostBulletBuilder.setApplication((Application) applicationContext);
        hostBulletBuilder.setGeckoUnzipType(ABManager.getInstance().getIntValue(true, "gecko_unzip_type", 31744, 1));
        hostBulletBuilder.setRifleResourceLoadDepend(new IResourceLoadDepend() { // from class: com.ss.android.ugc.aweme.services.ECBulletInitializer.init.2
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public List<String> getOfflineHostPrefix() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public IResourceLoadStrategy getResourceLoadStrategy() {
                return new GeckoXResourceLoadStrategy();
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public String getGeckoAccessKey() {
                String strLIZ = C1532150pre.LJ.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
                return strLIZ;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public String getGeckoHost() {
                C1532150pre.LJ.getClass();
                String str = C1532120prb.LIZ;
                return "gecko.zijieapi.com";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public String getOfflineRootDir() {
                String strLJFF = C1532150pre.LJ.LJFF();
                Intrinsics.checkNotNullExpressionValue(strLJFF, "offlineRootDirWithoutAccessKey(...)");
                return strLJFF;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public String getGeckoLocalInfo() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "live_gecko";
                }
                return (String) callScope.getCallResult().value;
            }
        });
    }
}
