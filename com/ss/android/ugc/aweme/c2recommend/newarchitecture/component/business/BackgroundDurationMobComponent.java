package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B8J;
import X.C438300H0n;
import X.C978530bSi;
import X.InterfaceC1231840i3H;
import X.InterfaceC1682730tmW;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.api.tab.ITabSwitcher;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFloatPlayerExp;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.BackgroundDurationMobComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.experiment.C2HomeBackgroundStrategyExp;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BackgroundDurationMobComponent extends C1B8J implements InterfaceC1231840i3H {
    public boolean d;
    public long e;
    public final IntentFilter l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8841m;
    public final String b = "c2_home_background";
    public String c = "";
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(283));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(282));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 278));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 283));
    public final ActivityStack.OnAppBackGroundListener j = new ActivityStack.OnAppBackGroundListener() { // from class: X.1BKc
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            String strCurrentShowTab;
            BackgroundDurationMobComponent backgroundDurationMobComponent = this.a;
            backgroundDurationMobComponent.c = backgroundDurationMobComponent.k.LIZ;
            boolean z = ActivityStack.getTopActivity() instanceof IMainActivity;
            ITopTabAbility iTopTabAbility = (ITopTabAbility) this.a.f.getValue();
            if (iTopTabAbility != null) {
                strCurrentShowTab = iTopTabAbility.currentShowTab(true);
            } else {
                strCurrentShowTab = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(strCurrentShowTab, "homepage_square");
            if (z && zAreEqual) {
                BackgroundDurationMobComponent backgroundDurationMobComponent2 = this.a;
                backgroundDurationMobComponent2.d = true;
                backgroundDurationMobComponent2.e = System.currentTimeMillis();
            }
        }
    };
    public final C438300H0n k = new C438300H0n();

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        ActivityStack.removeAppBackGroundListener(this.j);
        if (this.f8841m) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(AppContextManager.INSTANCE.getApplicationContext(), this.k);
                this.f8841m = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.new8.com3.bu.BackgroundDurationMobComponent", "unr1rec4", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public BackgroundDurationMobComponent() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        this.l = intentFilter;
    }

    public final void LJJIIJZLJL() {
        if (this.i.getValue() == null) {
            return;
        }
        FeedUnreadIndexHolder.LIZ.getClass();
        int iLIZLLL = FeedUnreadIndexHolder.LIZLLL("homepage_hot");
        if (iLIZLLL <= 0) {
            return;
        }
        Context context = LJIILIIL().getContext();
        VerticalViewPager verticalViewPagerLa1 = null;
        if (context != null && DialogShowingManager.Companion.getInstance(context).isAnyDialogShowing(true)) {
            return;
        }
        InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) this.i.getValue();
        Intrinsics.checkNotNull(interfaceC1682730tmW);
        int iMax = Math.max(interfaceC1682730tmW.getCurrentPosition(), iLIZLLL);
        InterfaceC1682730tmW interfaceC1682730tmW2 = (InterfaceC1682730tmW) this.i.getValue();
        if (interfaceC1682730tmW2 != null) {
            verticalViewPagerLa1 = interfaceC1682730tmW2.la1();
        }
        if ((verticalViewPagerLa1 instanceof VerticalViewPager) && verticalViewPagerLa1 != null) {
            verticalViewPagerLa1.LJJIL(iMax, false);
        }
    }

    @Override // X.C1B8J
    public final void onResume() {
        String strCurrentShowTab;
        final int iIntValue;
        boolean z = ActivityStack.getTopActivity() instanceof IMainActivity;
        ITopTabAbility iTopTabAbility = (ITopTabAbility) this.f.getValue();
        String strCurrentShowTab2 = null;
        if (iTopTabAbility != null) {
            strCurrentShowTab = iTopTabAbility.currentShowTab(true);
        } else {
            strCurrentShowTab = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(strCurrentShowTab, "homepage_square");
        IHomeTabAbilityCommon iHomeTabAbilityCommon = (IHomeTabAbilityCommon) this.g.getValue();
        if (iHomeTabAbilityCommon != null) {
            strCurrentShowTab2 = iHomeTabAbilityCommon.currentShowTab();
        }
        boolean zAreEqual2 = Intrinsics.areEqual(strCurrentShowTab2, "homepage_home");
        if (!C2HomeBackgroundStrategyExp.LIZ().getStrategy().getHomepageHomeOnly()) {
            zAreEqual2 = true;
        }
        if (z && zAreEqual && this.d && zAreEqual2) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
            if (C2HomeBackgroundStrategyExp.LIZ().getEnableBackStrategy()) {
                String str = this.c;
                if (jCurrentTimeMillis >= C2HomeBackgroundStrategyExp.LIZ().getStrategy().getBackgroundTime() && ((!(!C2HomeBackgroundStrategyExp.LIZ().getStrategy().getBackgroundReasonBlackList().isEmpty()) || !C2HomeBackgroundStrategyExp.LIZ().getStrategy().getBackgroundReasonBlackList().contains(str)) && (!C2HomeBackgroundStrategyExp.LIZ().getStrategy().getBackgroundReasonWhiteList().isEmpty()) && (C2HomeBackgroundStrategyExp.LIZ().getStrategy().getBackgroundReasonWhiteList().contains("all") || C2HomeBackgroundStrategyExp.LIZ().getStrategy().getBackgroundReasonWhiteList().contains(str)))) {
                    if (C2RecFloatPlayerExp.LIZIZ()) {
                        C978530bSi c978530bSi = C978530bSi.LIZ;
                        ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this, 284);
                        c978530bSi.getClass();
                        C978530bSi.LIZJ(aLambdaS877S0100000_46);
                    } else {
                        if (C2HomeBackgroundStrategyExp.LIZ().getStrategy().getScrollToNextUnreadVideo()) {
                            LJJIIJZLJL();
                        }
                        ITabSwitcher iTabSwitcher = (ITabSwitcher) this.f.getValue();
                        if (iTabSwitcher != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("enterType", "background");
                            iTabSwitcher.switchToTab("homepage_hot", bundle);
                        }
                    }
                }
            }
            if (jCurrentTimeMillis > 0 && C2HomeBackgroundStrategyExp.LIZ().getEnableMob()) {
                final String str2 = this.c;
                Integer num = (Integer) this.h.getValue();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Task.callInBackground(new Callable() { // from class: X.01yO
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String str3 = this.a.b;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str2);
                        eventMapBuilderNewBuilder.appendParam("nav_bar_height", iIntValue);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.BackgroundDurationMobComponent", "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.BackgroundDurationMobComponent$mobBackToApp$1", "call", "()V", "0");
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        this.k.LIZ = "";
        this.c = "";
        this.d = false;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ActivityStack.addAppBackGroundListener(this.j);
        if (!this.f8841m) {
            if (Build.VERSION.SDK_INT >= 34) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(AppContextManager.INSTANCE.getApplicationContext(), this.k, this.l, null, null, 4);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(AppContextManager.INSTANCE.getApplicationContext(), this.k, this.l, null, null);
            }
            this.f8841m = true;
        }
    }
}
