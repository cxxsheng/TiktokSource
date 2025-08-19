package com.ss.android.ugc.aweme.miniapp_business.impl;

import X.C1119520f87;
import X.InterfaceC1252720iax;
import android.app.Activity;
import android.content.Intent;
import androidx.lifecycle.ViewModel;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.IMicroAppService;
import com.ss.android.ugc.aweme.homepage.miniapp_business.component.MARequestPermissionsComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class MicroAppServiceImpl implements IMicroAppService {
    public static volatile MicroAppServiceImpl LIZ;

    public static MicroAppServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (MicroAppServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MicroAppServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0f87] */
    @Override // com.ss.android.ugc.aweme.IMicroAppService
    public final C1119520f87 LIZIZ() {
        return new InterfaceC1252720iax() { // from class: X.0f87
            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZJ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZLLL(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final String getName() {
                return "MiniAppBizLaunchModeInfoGetter";
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZ(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                String name = launchedActivity.getClass().getName();
                if (!Intrinsics.areEqual(name, "com.ss.android.ugc.aweme.minigame_impl.bdp.view.ShortcutProxyActivity") && !Intrinsics.areEqual(name, "com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.ShortcutProxyActivity")) {
                    return null;
                }
                return new C1148920ftX("open_applets");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.IMicroAppService
    public final List<BaseComponent<ViewModel>> LIZ() {
        return CollectionsKt__CollectionsKt.mutableListOf(new MARequestPermissionsComponent());
    }

    @Override // com.ss.android.ugc.aweme.IMicroAppService
    public final void injectRouteOutParamIntent(String certId, String bizParamsJson, Intent intent) {
        Intrinsics.checkNotNullParameter(certId, "certId");
        Intrinsics.checkNotNullParameter(bizParamsJson, "bizParamsJson");
        Intrinsics.checkNotNullParameter(intent, "intent");
        RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
        routeOutCertDataHelper.injectRouteOutCertIdToIntent(certId, intent);
        try {
            routeOutCertDataHelper.injectBizReportParamsToIntent(intent, KtSafeMethodExtensionKt.toMap(new JSONObject(bizParamsJson)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.miniapp_business.im.MicroAppServiceImpl", "injectRouteOutParamIntent", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MicroAppServiceImpl", e);
        }
    }
}
