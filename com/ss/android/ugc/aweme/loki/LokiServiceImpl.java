package com.ss.android.ugc.aweme.loki;

import X.C1532120prb;
import X.C1532150pre;
import X.C1544500qBZ;
import X.C1565410qjI;
import X.C1565470qjO;
import X.C1565870qk2;
import X.C1573640qwZ;
import X.C1575190qz4;
import X.C2052607uD;
import X.InterfaceC1574810qyS;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ad.sdk.api.gecko.AdGeckoUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.gecko.GeckoXNetImpl;
import com.ss.android.ugc.aweme.loki.settings.LokiForceInitLynxEnvSettings;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;

/* loaded from: classes26.dex */
public final class LokiServiceImpl implements ILokiService {
    public static volatile LokiServiceImpl LJFF;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final Object LIZ = new Object();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(335));
    public final C2052607uD LJ = C2052607uD.LIZ;

    public static LokiServiceImpl LIZLLL() {
        if (LJFF == null) {
            synchronized (LokiServiceImpl.class) {
                if (LJFF == null) {
                    LJFF = new LokiServiceImpl();
                }
            }
        }
        return LJFF;
    }

    public final C1565410qjI LJ() {
        return (C1565410qjI) this.LIZLLL.getValue();
    }

    public static ILokiService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILokiService.class, false);
        if (serviceFromMap != null) {
            return (ILokiService) serviceFromMap;
        }
        return LIZLLL();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public static void LJI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.loki.ILokiService
    public final C1573640qwZ LIZIZ() {
        if (!isInitialized() && !C1565870qk2.LIZ()) {
            return null;
        }
        return new C1573640qwZ();
    }

    @Override // com.ss.android.ugc.aweme.loki.ILokiService
    public final boolean isInitialized() {
        if (((Boolean) LokiForceInitLynxEnvSettings.LIZ.getValue()).booleanValue()) {
            if (this.LIZJ && this.LIZIZ) {
                return true;
            }
            return false;
        }
        if (!this.LIZJ) {
            this.LIZJ = LynxServiceImpl.LIZLLL().LIZ();
        }
        if (this.LIZJ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.loki.ILokiService
    public final void LIZ() {
        IHostContextDepend iHostContextDepend;
        Application application;
        Application application2;
        if (!this.LIZIZ) {
            ClassLoader classLoader = LokiServiceImpl.class.getClassLoader();
            if (classLoader != null) {
                C1565470qjO.LIZ = classLoader;
            }
            C1565470qjO c1565470qjO = C1565470qjO.LIZJ;
            c1565470qjO.LIZIZ(new ALambdaS915S0100000_31(this, 186));
            c1565470qjO.LIZIZ(new ALambdaS915S0100000_31(this, 185));
            this.LIZIZ = true;
        }
        if (!this.LIZJ) {
            ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
            if (((Boolean) LokiForceInitLynxEnvSettings.LIZ.getValue()).booleanValue()) {
                IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend2 != null && (application2 = iHostContextDepend2.getApplication()) != null) {
                    iLynxServiceLIZLLL.LIZIZ(application2, new ILynxService.OnLynxInitialized() { // from class: X.0qjJ
                        @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                        public final void onSuccess() {
                            this.LIZ.LIZJ = true;
                        }

                        @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                        public final void onFailed(Throwable th) {
                            this.LIZ.LIZJ = false;
                        }
                    });
                }
                AdALogHelper.LIZIZ("LokiService", "force init lynx finish");
            } else if (!iLynxServiceLIZLLL.LIZ() && (iHostContextDepend = C1544500qBZ.LIZLLL) != null && (application = iHostContextDepend.getApplication()) != null) {
                iLynxServiceLIZLLL.LIZIZ(application, new ILynxService.OnLynxInitialized() { // from class: X.0qjK
                    @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                    public final void onSuccess() {
                        this.LIZ.LIZJ = true;
                    }

                    @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                    public final void onFailed(Throwable th) {
                        this.LIZ.LIZJ = false;
                    }
                });
            }
        }
        LJI();
    }

    @Override // com.ss.android.ugc.aweme.loki.ILokiService
    public final void preload(List<String> components) {
        Intrinsics.checkNotNullParameter(components, "components");
        if (!LJ().LJ()) {
            return;
        }
        C1565470qjO c1565470qjO = C1565470qjO.LIZJ;
        c1565470qjO.LIZIZ(new ALambdaS915S0100000_31(this, 186));
        C1575190qz4 c1575190qz4 = new C1575190qz4(LJ().LIZLLL(), LJ().LIZIZ() * 1000, LJ().LIZJ(), LJ().LIZ(), LJ().LJFF());
        IHostResourceLoadDepend iHostResourceLoadDepend = new IHostResourceLoadDepend() { // from class: X.0qjj
            @Override // com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend
            public final String LIZ(String str) {
                if (Intrinsics.areEqual(str, "full_screen_container")) {
                    return C1565670qji.LIZ();
                }
                if (Intrinsics.areEqual(str, "reward_ad")) {
                    return AdGeckoUtils.LIZ();
                }
                return C1565550qjW.LIZ();
            }

            @Override // com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend
            public final void LIZIZ(String str, C1575060qyr callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
            }
        };
        InterfaceC1574810qyS interfaceC1574810qySLIZ = c1565470qjO.LIZ();
        if (interfaceC1574810qySLIZ != null) {
            interfaceC1574810qySLIZ.preloadTemplateResource(components, iHostResourceLoadDepend, c1575190qz4);
        }
    }

    public final GeckoClient LJFF(String str) {
        String deviceId;
        String region;
        Context applicationContext;
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        GeckoClient geckoClientCreate = null;
        if (iHostContextDepend != null) {
            deviceId = iHostContextDepend.getDeviceId();
        } else {
            deviceId = null;
        }
        if (TextUtils.isEmpty(deviceId)) {
            return null;
        }
        IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
        if (iHostContextDepend2 != null) {
            region = iHostContextDepend2.getRegion();
        } else {
            region = null;
        }
        File fileLJI = C1532150pre.LJ.LJI();
        IHostContextDepend iHostContextDepend3 = C1544500qBZ.LIZLLL;
        if (iHostContextDepend3 != null && (applicationContext = iHostContextDepend3.getApplicationContext()) != null) {
            try {
                GeckoConfig.Builder builder = new GeckoConfig.Builder(applicationContext);
                String str2 = C1532120prb.LIZ;
                builder.host("gecko.zijieapi.com");
                builder.netStack((INetWork) new GeckoXNetImpl());
                builder.statisticMonitor((IStatisticMonitor) this.LJ);
                builder.needServerMonitor(false);
                builder.appVersion(AppContextManager.INSTANCE.getBussinessVersionName());
                builder.appId(r1.getAppId());
                builder.region(region);
                builder.accessKey(str);
                builder.allLocalAccessKeys(str);
                builder.deviceId(deviceId);
                builder.resRootDir(fileLJI);
                builder.setEnableSync(true);
                geckoClientCreate = GeckoClient.create(builder.build());
                return geckoClientCreate;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lok.lok28", "ingecxcli", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return geckoClientCreate;
    }
}
