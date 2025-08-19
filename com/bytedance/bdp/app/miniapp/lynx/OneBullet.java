package com.bytedance.bdp.app.miniapp.lynx;

import X.C2226341By9;
import X.C2226491ByO;
import X.C2226501ByP;
import X.C2226541ByT;
import X.InterfaceC2226711Byk;
import android.app.Application;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.bytedance.bdp.app.miniapp.lynx.view.CardView;
import com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletCard;
import com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletPopup;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.StartUpParam;
import com.tt.miniapp.lynx.model.ContainerType;
import com.tt.miniapp.lynx.model.ShowLevel;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS135S1000000_47;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OneBullet {
    public static final boolean LIZ = BdpDynamicContainerSettingsHelper.INSTANCE.getUseV2();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(22));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(21));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(20));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(19));

    public static ConcurrentHashMap LIZIZ() {
        return (ConcurrentHashMap) LJ.getValue();
    }

    public static void LJI(JsEventSubscriber jsEventSubscriber) {
        Intrinsics.checkNotNullParameter(jsEventSubscriber, "jsEventSubscriber");
        EventCenter.unregisterJsEventSubscriber("ma_publish_to_tma_event", jsEventSubscriber);
        EventCenter.unregisterJsEventSubscriber("ma_publish_to_client_event", jsEventSubscriber);
        LIZIZ().clear();
    }

    public static String LIZ(String containerId) {
        InterfaceC2226711Byk interfaceC2226711Byk;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        if (LIZ) {
            C2226501ByP c2226501ByPLIZJ = C2226341By9.LIZJ(containerId);
            if (c2226501ByPLIZJ == null) {
                return "something is null";
            }
            String str = c2226501ByPLIZJ.LIZLLL;
            if (Intrinsics.areEqual(str, ContainerType.LYNX_POPUP.getValue())) {
                interfaceC2226711Byk = (MiniAppBulletPopup) LIZIZ.getValue();
            } else if (Intrinsics.areEqual(str, ContainerType.LYNX_CARD.getValue())) {
                interfaceC2226711Byk = (MiniAppBulletCard) LIZLLL.getValue();
            } else {
                if (!Intrinsics.areEqual(str, ContainerType.LYNX_PAGE.getValue())) {
                    return "not support type";
                }
                interfaceC2226711Byk = (MiniAppBulletPopup) LIZJ.getValue();
            }
            return interfaceC2226711Byk.ie(containerId);
        }
        C2226501ByP c2226501ByPLIZJ2 = C2226341By9.LIZJ(containerId);
        if (c2226501ByPLIZJ2 == null) {
            return "something is null";
        }
        String str2 = c2226501ByPLIZJ2.LIZLLL;
        if (Intrinsics.areEqual(str2, ContainerType.LYNX_POPUP.getValue())) {
            BdpPool.runOnMain(new ALambdaS135S1000000_47(containerId, 2));
            return null;
        }
        if (Intrinsics.areEqual(str2, ContainerType.LYNX_CARD.getValue())) {
            CardView cardView = c2226501ByPLIZJ2.LJIIL;
            if (cardView != null) {
                cardView.LJJ();
                return null;
            }
            return "bulletContainer is null";
        }
        if (!Intrinsics.areEqual(str2, ContainerType.LYNX_PAGE.getValue())) {
            return "not support type";
        }
        BdpPool.runOnMain(new ALambdaS135S1000000_47(containerId, 3));
        return null;
    }

    public static void LJ(String eventName, JsEventSubscriber jsEventSubscriber, String containerId) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsEventSubscriber, "jsEventSubscriber");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        EventCenter.registerJsEventSubscriber(eventName, jsEventSubscriber, containerId);
    }

    public static void LIZJ(BdpAppContext context, StartUpParam startUpParam, IBulletLifecycleListener iBulletLifecycleListener) {
        String containerType;
        String value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        if (TextUtils.isEmpty(startUpParam.getContainerType())) {
            containerType = ContainerType.LYNX_POPUP.getValue();
        } else {
            containerType = startUpParam.getContainerType();
        }
        if (containerType == null) {
            containerType = ContainerType.LYNX_POPUP.getValue();
        }
        String showLevel = startUpParam.getShowLevel();
        if (showLevel != null && showLevel.length() != 0) {
            value = startUpParam.getShowLevel();
        } else {
            value = ShowLevel.PAGE.getValue();
        }
        if (value == null) {
            value = ShowLevel.PAGE.getValue();
        }
        C2226501ByP c2226501ByP = new C2226501ByP(startUpParam.getDelay2LCP(), string, context.getAppInfo().getAppId(), startUpParam.getTag(), containerType, value, startUpParam.getSchema(), startUpParam.getWebviewId(), startUpParam.getExtra());
        Application application = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
        Intrinsics.checkNotNullExpressionValue(application, "application");
        bdpBulletService.ensureEnvInit(application);
        ALambdaS320S0300000_47 aLambdaS320S0300000_47 = new ALambdaS320S0300000_47(context, c2226501ByP, new C2226491ByO(context, c2226501ByP, iBulletLifecycleListener), 4);
        if (c2226501ByP.LJIIIIZZ) {
            c2226501ByP.LJIIJ = false;
            ((LaunchTaskOptService) context.getService(LaunchTaskOptService.class)).delayIOTask("OneBullet", aLambdaS320S0300000_47);
        } else {
            aLambdaS320S0300000_47.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.bdp.appbase.context.BdpAppContext r22, X.C2226501ByP r23, com.tt.miniapp.lynx.IBulletLifecycleListener r24) {
        /*
            Method dump skipped, instructions count: 835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.lynx.OneBullet.LIZLLL(com.bytedance.bdp.appbase.context.BdpAppContext, X.1ByP, com.tt.miniapp.lynx.IBulletLifecycleListener):void");
    }

    public static void LJFF(C2226501ByP c2226501ByP, C2226541ByT c2226541ByT, BulletLocation bulletLocation, IBulletLifecycleListener iBulletLifecycleListener) {
        CardView cardView = c2226541ByT.LIZLLL;
        if (cardView != null) {
            ViewGroup viewGroup = c2226501ByP.LJIILIIL;
            if (viewGroup instanceof AppbrandSinglePage) {
                Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type com.tt.miniapp.page.AppbrandSinglePage");
                ((AppbrandSinglePage) viewGroup).addBulletContainers(cardView, bulletLocation);
                c2226501ByP.LJIILJJIL = true;
            } else if (viewGroup instanceof AppbrandViewWindowRoot) {
                Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type com.tt.miniapp.page.AppbrandViewWindowRoot");
                ((AppbrandViewWindowRoot) viewGroup).addBulletContainers(cardView, bulletLocation, iBulletLifecycleListener, c2226501ByP.LJIIJ);
                c2226501ByP.LJIILJJIL = true;
            } else {
                if (iBulletLifecycleListener == null) {
                    return;
                }
                iBulletLifecycleListener.onLoadFailed("unbelivable");
            }
        }
    }
}
