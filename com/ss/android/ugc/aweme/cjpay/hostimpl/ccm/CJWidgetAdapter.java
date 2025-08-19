package com.ss.android.ugc.aweme.cjpay.hostimpl.ccm;

import X.InterfaceC1110430etS;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.caijing.sdk.biz.ccm.api.data.CJDesktopWidgetStatusInfo;
import com.bytedance.caijing.sdk.biz.ccm.api.host.ICJDesktopWidgetListener;
import com.bytedance.caijing.sdk.biz.ccm.api.host.ICJWidgetAdapter;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class CJWidgetAdapter implements ICJWidgetAdapter {
    public static final CJWidgetAdapter LIZ = new CJWidgetAdapter();

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.ICJWidgetAdapter
    public final boolean checkWidgetInstalled() {
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = AppWidgetKey.DESKTOP_ICON_CCM;
        installStatusUtilLIZIZ.getClass();
        return InstallStatusUtil.LJIIIIZZ(appWidgetKey);
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.ICJWidgetAdapter
    public final void clearUGWidgetListener(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        DesktopAppServiceImpl.LJIIZILJ().LJIIJJI(sceneName);
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.ICJWidgetAdapter
    public final void changeWidgetEnabled(boolean z) {
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = AppWidgetKey.DESKTOP_ICON_CCM;
        installStatusUtilLIZIZ.getClass();
        InstallStatusUtil.LIZ(appWidgetKey, z);
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.ICJWidgetAdapter
    public final void registerUGWidgetListener(String sceneName, final ICJDesktopWidgetListener listener) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        clearUGWidgetListener(sceneName);
        DesktopAppServiceImpl.LJIIZILJ().LJI(sceneName, new InterfaceC1110430etS(listener) { // from class: X.0et7
            public final ICJDesktopWidgetListener a;

            {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a = listener;
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILIIL(C1110350etK sceneInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                this.a.onDesktopAppGuideInstallRepeat(null);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                this.a.onDesktopAppStatusChange(new CJDesktopWidgetStatusInfo(desktopAppStatusChangeInfo.LIZ, desktopAppStatusChangeInfo.LIZIZ, desktopAppStatusChangeInfo.LIZJ, desktopAppStatusChangeInfo.LIZLLL, desktopAppStatusChangeInfo.LJ, desktopAppStatusChangeInfo.LJFF, desktopAppStatusChangeInfo.LJI, desktopAppStatusChangeInfo.LJII, desktopAppStatusChangeInfo.LJIIIIZZ, desktopAppStatusChangeInfo.LJIIIZ));
            }

            @Override // X.InterfaceC1110430etS
            public final void LIZIZ(C1110350etK sceneInfo, String failType) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(failType, "failType");
                this.a.onDesktopShowFailed(null);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJ(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                this.a.onDesktopAppInstallShow(null);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                this.a.onDesktopAppInstallClick(null);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILJJIL(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                this.a.onDesktopAppGuideClick(null);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                this.a.onDesktopAppGuideShow(new CJDesktopWidgetStatusInfo(desktopAppStrategyInfo.LIZ, desktopAppStrategyInfo.LIZIZ, desktopAppStrategyInfo.LIZJ, desktopAppStrategyInfo.LIZLLL, desktopAppStrategyInfo.LJ, desktopAppStrategyInfo.LJFF, sceneInfo.LIZLLL.LIZIZ()));
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILLIIL(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                this.a.onDesktopAppGuideDismiss(new CJDesktopWidgetStatusInfo(desktopAppStrategyInfo.LIZ, desktopAppStrategyInfo.LIZIZ, desktopAppStrategyInfo.LIZJ, desktopAppStrategyInfo.LIZLLL, desktopAppStrategyInfo.LJ, desktopAppStrategyInfo.LJFF, sceneInfo.LIZLLL.LIZIZ()));
            }
        });
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.ICJWidgetAdapter
    public final void checkCanShowWidgetGuide(String sceneName, String enterFrom, String guideStyleType, String passControlLevel, Function2<? super Boolean, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideStyleType, "guideStyleType");
        Intrinsics.checkNotNullParameter(passControlLevel, "passControlLevel");
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData(sceneName, enterFrom, guideStyleType, passControlLevel, "0", StringBuilderCache.release(sb), null);
        ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(function2, (Function2<? super Boolean, ? super SceneStrategyData, Unit>) 20);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, null, true, null, aLambdaS941S0100000_4);
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.ICJWidgetAdapter
    public final void showWidgetGuide(String sceneName, String enterFrom, String guideStyleType, String passControlLevel, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideStyleType, "guideStyleType");
        Intrinsics.checkNotNullParameter(passControlLevel, "passControlLevel");
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData(sceneName, enterFrom, guideStyleType, passControlLevel, "0", StringBuilderCache.release(sb), jSONObject);
        desktopAppManager.getClass();
        DesktopAppManager.LJIIZILJ(true, desktopRequestData);
    }
}
