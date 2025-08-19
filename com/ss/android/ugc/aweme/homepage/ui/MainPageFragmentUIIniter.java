package com.ss.android.ugc.aweme.homepage.ui;

import X.C0M1D;
import X.C0X7J;
import X.C1259950imc;
import X.C1277010jE8;
import X.C1BQH;
import X.C2248551Css;
import X.C800620VMb;
import X.C818850VxY;
import X.C997103oM;
import X.InterfaceC2209471BSs;
import android.content.Intent;
import android.view.View;
import android.widget.TabWidget;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class MainPageFragmentUIIniter {
    public FragmentTabHost LIZ;
    public C1BQH LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(final AbsFragment fragment, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1BQH c1bqh;
        FragmentTabHost fragmentTabHost;
        TabWidget tabWidget;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Lifecycle lifecycle = fragment.getLifecycle();
        C0X7J c0x7jLJI = C0X7J.LJI();
        Intrinsics.checkNotNullExpressionValue(c0x7jLJI, "get(...)");
        lifecycle.addObserver(c0x7jLJI);
        FragmentTabHost fragmentTabHost2 = this.LIZ;
        if (fragmentTabHost2 != null) {
            fragmentTabHost2.setup(fragment.getActivity(), fragment.getChildFragmentManager(), R.id.ztr);
        }
        FragmentTabHost fragmentTabHost3 = this.LIZ;
        if (fragmentTabHost3 != null && (tabWidget = fragmentTabHost3.getTabWidget()) != null) {
            tabWidget.setVisibility(8);
        }
        if ((fragment instanceof FragmentTabHost.OnTabSwitchListener) && (fragmentTabHost = this.LIZ) != null) {
            fragmentTabHost.setOnTabSwitchListener((FragmentTabHost.OnTabSwitchListener) fragment);
        }
        if (fragment.getActivity() == null) {
            return;
        }
        FragmentActivity activity = fragment.getActivity();
        Intrinsics.checkNotNull(activity);
        C1BQH c1bqhLIZ = C0M1D.LIZ(activity);
        this.LIZIZ = c1bqhLIZ;
        if (c1bqhLIZ != null) {
            FragmentTabHost tabHost = this.LIZ;
            Intrinsics.checkNotNull(tabHost);
            Intrinsics.checkNotNullParameter(tabHost, "tabHost");
            c1bqhLIZ.Yk1().IV0(tabHost);
        }
        if ((fragment instanceof InterfaceC2209471BSs) && (c1bqh = this.LIZIZ) != null) {
            c1bqh.x7((InterfaceC2209471BSs) fragment);
        }
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LIZLLL("method_main_page_add_tab_duration", false);
        FragmentActivity activity2 = fragment.getActivity();
        Intrinsics.checkNotNull(activity2);
        Intent intent = activity2.getIntent();
        HomePageUIFrameService homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false);
        C1BQH c1bqh2 = this.LIZIZ;
        Intrinsics.checkNotNull(c1bqh2);
        Intrinsics.checkNotNull(intent);
        FragmentActivity activity3 = fragment.getActivity();
        Intrinsics.checkNotNull(activity3);
        homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.addTabToMainPageFragment(c1bqh2, intent, activity3);
        c1259950imc.LJI("method_main_page_add_tab_duration", false);
        FragmentTabHost fragmentTabHost4 = this.LIZ;
        if (fragmentTabHost4 != null) {
            TimonTransmit.android_view_View_post(fragmentTabHost4, new Runnable() { // from class: X.0jrU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).runInTabHostRunnable(fragment);
                }
            });
        }
        ALambdaS548S0200000_23 aLambdaS548S0200000_23 = new ALambdaS548S0200000_23(fragment, view, 26);
        Nunki nunki = C818850VxY.LIZ;
        if (nunki.LJIIIIZZ && nunki.LJII) {
            if (!C800620VMb.LIZ()) {
                aLambdaS548S0200000_23.invoke();
            } else {
                C1277010jE8.LIZLLL(aLambdaS548S0200000_23, new ALambdaS209S1100000_33("adapt_main_bottomtab", aLambdaS548S0200000_23, 22));
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nunki is not working!!!hasInit:");
            sb.append(nunki.LJII);
            NunkiLog.LIZIZ(StringBuilderCache.release(sb));
            aLambdaS548S0200000_23.invoke();
        }
        if (C2248551Css.LIZIZ.LJ() && view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_e_res_0x7f0a12fd)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        LocalTestApi localTestApi = LocalTest.get();
        FragmentActivity activity4 = fragment.getActivity();
        Intrinsics.checkNotNull(activity4);
        localTestApi.observeBottomTabLongClick(activity4);
    }
}
