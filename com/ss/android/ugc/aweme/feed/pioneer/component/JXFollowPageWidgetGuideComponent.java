package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C0G0B;
import X.C0O4K;
import X.C19471010zp;
import X.InterfaceC1110430etS;
import Y.AConsumerS112S0100000_25;
import android.appwidget.AppWidgetManager;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.JXFollowPageWidgetGuideComponent;
import com.ss.android.ugc.aweme.profile.presenter.FollowWidgetGuideFreqResponse;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class JXFollowPageWidgetGuideComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection j;
    public final String d = "JXFollowPageWidgetGuideComponent";
    public long e;
    public final TransmitHandler f;
    public JXFollowPageWidgetGuideComponent$start30sTimer$1 g;
    public boolean h;
    public boolean i;

    static {
        ArrayList arrayList = new ArrayList(4);
        j = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_HANDLE_PAGE_STOP, false, "handlePageStop"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_PAUSE, false, "handlePause"));
        arrayList.add(new C0O4K(103, 0, FollowPageState.ON_HANDLE_PAGE_RESUME, false, "handlePageResume"));
        arrayList.add(new C0O4K(104, 0, FollowPageState.ON_RESUME, false, "handleResume"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "JXFollowPageWidgetGuideComponent";
    }

    public JXFollowPageWidgetGuideComponent() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "JXFollowPageWidgetGuideComponent_<init>_handler");
        this.f = transmitHandler;
    }

    public static void LJIIZILJ() {
        if (DeviceUtils.isMiui() && Build.VERSION.SDK_INT >= 26) {
            RomStatusUtil.LIZ.getClass();
            if (RomStatusUtil.LIZIZ() >= 125 && AppWidgetManager.getInstance(AppContextManager.INSTANCE.getApplicationContext()).isRequestPinAppWidgetSupported()) {
                DesktopAppServiceImpl.LJIIZILJ().LIZLLL("follow_widget", "homepage_follow");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.ss.android.ugc.aweme.feed.pioneer.component.JXFollowPageWidgetGuideComponent$start30sTimer$1, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.ss.android.ugc.aweme.feed.pioneer.component.JXFollowPageWidgetGuideComponent$start30sTimer$1, java.lang.Runnable] */
    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        if (i == 101) {
            LJIIZILJ();
            this.i = false;
            JXFollowPageWidgetGuideComponent$start30sTimer$1 jXFollowPageWidgetGuideComponent$start30sTimer$1 = this.g;
            if (jXFollowPageWidgetGuideComponent$start30sTimer$1 != null) {
                QmiHandler.removeCallbacks2(this.f, jXFollowPageWidgetGuideComponent$start30sTimer$1);
                return;
            }
            return;
        }
        if (i == 102) {
            LJIIZILJ();
            this.i = false;
            JXFollowPageWidgetGuideComponent$start30sTimer$1 jXFollowPageWidgetGuideComponent$start30sTimer$12 = this.g;
            if (jXFollowPageWidgetGuideComponent$start30sTimer$12 != null) {
                QmiHandler.removeCallbacks2(this.f, jXFollowPageWidgetGuideComponent$start30sTimer$12);
                return;
            }
            return;
        }
        if (i == 103) {
            this.i = true;
            if (!this.h) {
                JXFollowPageWidgetGuideComponent$start30sTimer$1 jXFollowPageWidgetGuideComponent$start30sTimer$13 = this.g;
                if (jXFollowPageWidgetGuideComponent$start30sTimer$13 != null) {
                    QmiHandler.removeCallbacks2(this.f, jXFollowPageWidgetGuideComponent$start30sTimer$13);
                }
                this.e = System.currentTimeMillis();
                ?? r1 = new Runnable() { // from class: com.ss.android.ugc.aweme.feed.pioneer.component.JXFollowPageWidgetGuideComponent$start30sTimer$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        JXFollowPageWidgetGuideComponent jXFollowPageWidgetGuideComponent = this.a;
                        if (jCurrentTimeMillis - jXFollowPageWidgetGuideComponent.e >= 30000) {
                            jXFollowPageWidgetGuideComponent.h = true;
                            Observable observableLIZ = C0G0B.LIZ(C19471010zp.LIZIZ.LJJIII());
                            final JXFollowPageWidgetGuideComponent jXFollowPageWidgetGuideComponent2 = this.a;
                            observableLIZ.subscribe(new AConsumerS112S0100000_25((Function1) new Function1<FollowWidgetGuideFreqResponse, Unit>() { // from class: com.ss.android.ugc.aweme.feed.pioneer.component.JXFollowPageWidgetGuideComponent$start30sTimer$1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(FollowWidgetGuideFreqResponse followWidgetGuideFreqResponse) {
                                    FollowWidgetGuideFreqResponse followWidgetGuideFreqResponse2 = followWidgetGuideFreqResponse;
                                    if (followWidgetGuideFreqResponse2.getStatusCode() == 0 && Intrinsics.areEqual(followWidgetGuideFreqResponse2.getCanShow(), Boolean.TRUE)) {
                                        InstallStatusUtil installStatusUtil = InstallStatusUtil.LIZ;
                                        AppWidgetKey appWidgetKey = AppWidgetKey.HOMEPAGE_FOLLOW_BIG_WIDGET;
                                        installStatusUtil.getClass();
                                        if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey) && !InstallStatusUtil.LJIIIIZZ(AppWidgetKey.HOMEPAGE_FOLLOW_SMALL_WIDGET)) {
                                            final JXFollowPageWidgetGuideComponent jXFollowPageWidgetGuideComponent3 = jXFollowPageWidgetGuideComponent2;
                                            jXFollowPageWidgetGuideComponent3.getClass();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Default_");
                                            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                                            if (strTryGetDeviceId == null) {
                                                strTryGetDeviceId = "empty";
                                            }
                                            sb.append(strTryGetDeviceId);
                                            sb.append('_');
                                            sb.append(System.currentTimeMillis());
                                            DesktopRequestData desktopRequestData = new DesktopRequestData("follow_widget", "homepage_follow", "none_guide", "", "0", StringBuilderCache.release(sb), null);
                                            if (DeviceUtils.isMiui() && Build.VERSION.SDK_INT >= 26) {
                                                RomStatusUtil.LIZ.getClass();
                                                if (RomStatusUtil.LIZIZ() >= 125 && AppWidgetManager.getInstance(AppContextManager.INSTANCE.getApplicationContext()).isRequestPinAppWidgetSupported()) {
                                                    DesktopAppServiceImpl.LJIIZILJ().LJIILIIL("follow_widget", "homepage_follow", new InterfaceC1110430etS() { // from class: X.0f4F
                                                        @Override // X.InterfaceC1110430etS
                                                        public final void LJIILIIL(C1110350etK sceneInfo) {
                                                            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                                                        }

                                                        @Override // X.InterfaceC1110430etS
                                                        public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                                                            Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                                                        }

                                                        @Override // X.InterfaceC1110430etS
                                                        public final void LIZIZ(C1110350etK c1110350etK, String str) {
                                                            C1105450elQ.LJFF(c1110350etK, str);
                                                        }

                                                        @Override // X.InterfaceC1110430etS
                                                        public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                                                            C1105450elQ.LJ(c1110350etK, c1110230et8);
                                                        }

                                                        @Override // X.InterfaceC1110430etS
                                                        public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                                                            C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
                                                        }

                                                        @Override // X.InterfaceC1110430etS
                                                        public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                                                            C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
                                                        }

                                                        @Override // X.InterfaceC1110430etS
                                                        public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                                                            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                                                            Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                                                            C1105450elQ.LIZJ(sceneInfo, desktopAppStrategyInfo);
                                                            C0G0B.LIZ(C19471010zp.LIZIZ.LJIILIIL("guide_show")).subscribe();
                                                        }

                                                        @Override // X.InterfaceC1110430etS
                                                        public final void LJIILJJIL(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                                                            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                                                            Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                                                            C1105450elQ.LIZ(sceneInfo, desktopAppGuideClickInfo);
                                                            if (Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, "install")) {
                                                                C0G0B.LIZ(C19471010zp.LIZIZ.LJIILIIL("install")).subscribe();
                                                            }
                                                            jXFollowPageWidgetGuideComponent3.getClass();
                                                            JXFollowPageWidgetGuideComponent.LJIIZILJ();
                                                        }
                                                    });
                                                }
                                            }
                                            DesktopAppManager.INSTANCE.getClass();
                                            DesktopAppManager.LJIIZILJ(false, desktopRequestData);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, 44), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this.a, 78), 44), new Action() { // from class: X.0fBW
                                @Override // io.reactivex.functions.Action
                                public final void run() {
                                }
                            }, new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(336), 44));
                        }
                    }
                };
                this.f.postDelayed(r1, 30000L);
                this.g = r1;
                return;
            }
            return;
        }
        if (i == 104 && this.i && !this.h) {
            JXFollowPageWidgetGuideComponent$start30sTimer$1 jXFollowPageWidgetGuideComponent$start30sTimer$14 = this.g;
            if (jXFollowPageWidgetGuideComponent$start30sTimer$14 != null) {
                QmiHandler.removeCallbacks2(this.f, jXFollowPageWidgetGuideComponent$start30sTimer$14);
            }
            this.e = System.currentTimeMillis();
            ?? r12 = new Runnable() { // from class: com.ss.android.ugc.aweme.feed.pioneer.component.JXFollowPageWidgetGuideComponent$start30sTimer$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JXFollowPageWidgetGuideComponent jXFollowPageWidgetGuideComponent = this.a;
                    if (jCurrentTimeMillis - jXFollowPageWidgetGuideComponent.e >= 30000) {
                        jXFollowPageWidgetGuideComponent.h = true;
                        Observable observableLIZ = C0G0B.LIZ(C19471010zp.LIZIZ.LJJIII());
                        final JXFollowPageWidgetGuideComponent jXFollowPageWidgetGuideComponent2 = this.a;
                        observableLIZ.subscribe(new AConsumerS112S0100000_25((Function1) new Function1<FollowWidgetGuideFreqResponse, Unit>() { // from class: com.ss.android.ugc.aweme.feed.pioneer.component.JXFollowPageWidgetGuideComponent$start30sTimer$1.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FollowWidgetGuideFreqResponse followWidgetGuideFreqResponse) {
                                FollowWidgetGuideFreqResponse followWidgetGuideFreqResponse2 = followWidgetGuideFreqResponse;
                                if (followWidgetGuideFreqResponse2.getStatusCode() == 0 && Intrinsics.areEqual(followWidgetGuideFreqResponse2.getCanShow(), Boolean.TRUE)) {
                                    InstallStatusUtil installStatusUtil = InstallStatusUtil.LIZ;
                                    AppWidgetKey appWidgetKey = AppWidgetKey.HOMEPAGE_FOLLOW_BIG_WIDGET;
                                    installStatusUtil.getClass();
                                    if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey) && !InstallStatusUtil.LJIIIIZZ(AppWidgetKey.HOMEPAGE_FOLLOW_SMALL_WIDGET)) {
                                        final JXFollowPageWidgetGuideComponent jXFollowPageWidgetGuideComponent3 = jXFollowPageWidgetGuideComponent2;
                                        jXFollowPageWidgetGuideComponent3.getClass();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Default_");
                                        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                                        if (strTryGetDeviceId == null) {
                                            strTryGetDeviceId = "empty";
                                        }
                                        sb.append(strTryGetDeviceId);
                                        sb.append('_');
                                        sb.append(System.currentTimeMillis());
                                        DesktopRequestData desktopRequestData = new DesktopRequestData("follow_widget", "homepage_follow", "none_guide", "", "0", StringBuilderCache.release(sb), null);
                                        if (DeviceUtils.isMiui() && Build.VERSION.SDK_INT >= 26) {
                                            RomStatusUtil.LIZ.getClass();
                                            if (RomStatusUtil.LIZIZ() >= 125 && AppWidgetManager.getInstance(AppContextManager.INSTANCE.getApplicationContext()).isRequestPinAppWidgetSupported()) {
                                                DesktopAppServiceImpl.LJIIZILJ().LJIILIIL("follow_widget", "homepage_follow", new InterfaceC1110430etS() { // from class: X.0f4F
                                                    @Override // X.InterfaceC1110430etS
                                                    public final void LJIILIIL(C1110350etK sceneInfo) {
                                                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                                                    }

                                                    @Override // X.InterfaceC1110430etS
                                                    public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                                                        Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                                                    }

                                                    @Override // X.InterfaceC1110430etS
                                                    public final void LIZIZ(C1110350etK c1110350etK, String str) {
                                                        C1105450elQ.LJFF(c1110350etK, str);
                                                    }

                                                    @Override // X.InterfaceC1110430etS
                                                    public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                                                        C1105450elQ.LJ(c1110350etK, c1110230et8);
                                                    }

                                                    @Override // X.InterfaceC1110430etS
                                                    public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                                                        C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
                                                    }

                                                    @Override // X.InterfaceC1110430etS
                                                    public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                                                        C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
                                                    }

                                                    @Override // X.InterfaceC1110430etS
                                                    public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                                                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                                                        Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                                                        C1105450elQ.LIZJ(sceneInfo, desktopAppStrategyInfo);
                                                        C0G0B.LIZ(C19471010zp.LIZIZ.LJIILIIL("guide_show")).subscribe();
                                                    }

                                                    @Override // X.InterfaceC1110430etS
                                                    public final void LJIILJJIL(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                                                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                                                        Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                                                        C1105450elQ.LIZ(sceneInfo, desktopAppGuideClickInfo);
                                                        if (Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, "install")) {
                                                            C0G0B.LIZ(C19471010zp.LIZIZ.LJIILIIL("install")).subscribe();
                                                        }
                                                        jXFollowPageWidgetGuideComponent3.getClass();
                                                        JXFollowPageWidgetGuideComponent.LJIIZILJ();
                                                    }
                                                });
                                            }
                                        }
                                        DesktopAppManager.INSTANCE.getClass();
                                        DesktopAppManager.LJIIZILJ(false, desktopRequestData);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }, 44), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this.a, 78), 44), new Action() { // from class: X.0fBW
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                            }
                        }, new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(336), 44));
                    }
                }
            };
            this.f.postDelayed(r12, 30000L);
            this.g = r12;
        }
    }
}
