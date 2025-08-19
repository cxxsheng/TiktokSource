package com.bytedance.android.ug.legacy.material;

import X.C039G;
import X.C0O4K;
import X.C1109370erk;
import X.InterfaceC1110430etS;
import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.android.ug.legacy.material.MaterialHalScreenComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MaterialHalScreenComponent extends BaseComponent<ViewModel> {
    public static final C1109370erk a;
    public static String b;
    public static long c;
    public static boolean d;
    public static DesktopRequestData e;
    public static final /* synthetic */ Collection f;

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MaterialHalScreenComponent";
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0erk] */
    static {
        ArrayList arrayList = new ArrayList(1);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_RESUME, false, "onResume"));
        a = new Object() { // from class: X.0erk
        };
        b = "";
        c = -1L;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        boolean booleanValue;
        DialogShowingManager companion;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity != null && (companion = DialogShowingManager.Companion.getInstance(validTopActivity)) != null) {
                companion.addHomepageEditPanelShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.0erl
                    @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                    public final void onGuideHide() {
                        MaterialHalScreenComponent.a.getClass();
                        MaterialHalScreenComponent.d = false;
                    }

                    @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                    public final void onGuideShow() {
                        MaterialHalScreenComponent.a.getClass();
                        MaterialHalScreenComponent.d = true;
                    }
                });
            }
            DesktopRequestData desktopRequestData = e;
            boolean z2 = false;
            if (desktopRequestData != null && !d) {
                DesktopAppServiceImpl.LJIIZILJ().LIZLLL(desktopRequestData.LIZ, desktopRequestData.getEnterFrom());
                DesktopAppServiceImpl.LJIIZILJ().LJIILIIL(desktopRequestData.LIZ, desktopRequestData.getEnterFrom(), new InterfaceC1110430etS() { // from class: X.0esF
                    @Override // X.InterfaceC1110430etS
                    public final void LJIILIIL(C1110350etK sceneInfo) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                        Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                        C1105450elQ.LJ(c1110350etK, c1110230et8);
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                        C1105450elQ.LIZJ(c1110350etK, c1110230et8);
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                        C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                        ALog.d("MaterialHalScreenComponent", "onDesktopAppInstallClick, dismiss install dialog");
                        C1027220cjF.LIZIZ().notifyMallBlockPopups(false, "ug_auction_ads");
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LJIILJJIL(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onDesktopAppGuideClick, click Target is ");
                        sb.append(desktopAppGuideClickInfo.LIZJ);
                        ALog.d("MaterialHalScreenComponent", StringBuilderCache.release(sb));
                        if (!Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, "install")) {
                            C1027220cjF.LIZIZ().notifyMallBlockPopups(false, "ug_auction_ads");
                        }
                    }

                    @Override // X.InterfaceC1110430etS
                    public final void LIZIZ(C1110350etK sceneInfo, String failType) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        ALog.d("MaterialHalScreenComponent", "onDesktopShowFailed, dismiss install dialog");
                        C1027220cjF.LIZIZ().notifyMallBlockPopups(false, "ug_auction_ads");
                        if (new C1110630etm().LJFF(sceneInfo.LIZLLL, sceneInfo.LIZJ)) {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "MaterialHalScreenComponent$showDesktopGuide$2_onDesktopShowFailed");
                            transmitHandler.post(new Runnable() { // from class: X.0HJQ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "小组件已添加至桌面");
                                }
                            });
                        } else {
                            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler2, "MaterialHalScreenComponent$showDesktopGuide$2_onDesktopShowFailed");
                            transmitHandler2.post(new Runnable() { // from class: X.07q6
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "添加失败请重新添加");
                                }
                            });
                        }
                    }
                });
                DesktopAppManager.INSTANCE.getClass();
                DesktopAppManager.LJIIZILJ(false, desktopRequestData);
                e = null;
                z2 = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResume, setting is ");
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("material_half_screen_setting", true);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.ex.mat12", "isact2", "java/lang/Exception", ProfileManager.VERSION);
                booleanValue = true;
            }
            sb.append(booleanValue);
            sb.append(", show DesktopGuide = ");
            sb.append(z2);
            sb.append(" schema is ");
            sb.append(b);
            ALog.d("MaterialHalScreenComponent", StringBuilderCache.release(sb));
            if (!z2) {
                try {
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.ug.leg.ex.mat12", "isact2", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (SettingsManager.getInstance().getBooleanValue("material_half_screen_setting", true)) {
                    if (StringExtKt.isNotNullOrEmpty(b)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start open schema, schema is ");
                        sb2.append(b);
                        ALog.i("MaterialHalScreenComponent", StringBuilderCache.release(sb2));
                        final String str = b;
                        final long j = c;
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), str);
                        smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0erj
                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onIntercept(String str2) {
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onMatched(String str2) {
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onMissed(String str2) {
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onSuccess() {
                                long jUptimeMillis = SystemClock.uptimeMillis() - j;
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("url", str);
                                eventMapBuilderNewBuilder.appendParam("cost_time", jUptimeMillis);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_material_half_screen_type", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.material.MaterialHalScreenComponent", "com.bytedance.android.ug.legacy.material.MaterialHalScreenComponent$onResume$1", "onSuccess", "()V", "0");
                                StringBuilder sb3 = new StringBuilder("schema is ");
                                MaterialHalScreenComponent.a.getClass();
                                sb3.append(MaterialHalScreenComponent.b);
                                sb3.append(", start time is ");
                                sb3.append(j);
                                sb3.append(" ,cost_time is ");
                                sb3.append(jUptimeMillis);
                                ALog.i("MaterialHalScreenComponent", sb3.toString());
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onActionResult(Object obj) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onActionResult result ");
                                sb3.append(obj);
                                ALog.i("MaterialHalScreenComponent", StringBuilderCache.release(sb3));
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onFail(String str2, String str3) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("schema is ");
                                MaterialHalScreenComponent.a.getClass();
                                sb3.append(MaterialHalScreenComponent.b);
                                sb3.append(", start time is ");
                                sb3.append(j);
                                sb3.append(" onFail error ");
                                sb3.append(str3);
                                ALog.e("MaterialHalScreenComponent", StringBuilderCache.release(sb3));
                            }
                        });
                        smartRouteBuildRoute.open();
                    }
                }
                b = "";
                c = -1L;
            }
        }
    }
}
