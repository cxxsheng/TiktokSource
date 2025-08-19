package com.ss.android.ugc.aweme.discover.ui;

import X.C1217580hgH;
import X.C899050Z8q;
import X.InterfaceC1217640hgN;
import X.InterfaceC1217870hgk;
import X.InterfaceC2348421GpZ;
import Y.ACListenerS42S0100000_4;
import android.animation.ArgbEvaluator;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchDialogFragment extends AmeBaseFragment implements OnShowHeightChangeListener {
    public static final /* synthetic */ int s = 0;
    public SearchNestedLayout c;
    public ViewGroup d;
    public ViewGroup e;
    public View f;
    public View g;
    public TextView h;
    public NestedScrollingChildFrameLayout j;
    public Fragment k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Integer> f9485m;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(229));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 184));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 185));
    public final Function1<? super Boolean, Unit> q = new ALambdaS910S0100000_26(this, 74);
    public int r = 1;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/SearchDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void ps(float f, float f2, float f3) {
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        uV();
    }

    public final void show() {
        SearchNestedLayout searchNestedLayout = this.c;
        if (searchNestedLayout != null) {
            searchNestedLayout.setMOnShowHeightChangeListener(this);
            SearchNestedLayout searchNestedLayout2 = this.c;
            if (searchNestedLayout2 != null) {
                searchNestedLayout2.setOnDialogListener(new InterfaceC2348421GpZ() { // from class: X.0hgm
                    @Override // X.InterfaceC2348421GpZ
                    public final void LIZ(boolean z) {
                        FragmentActivity activity;
                        FragmentManager supportFragmentManager;
                        Fragment fragmentFindFragmentByTag;
                        FragmentTransaction fragmentTransactionBeginTransaction;
                        if (!z && (activity = this.LIZ.getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("com.ss.android.ugc.aweme.discover.ui.SearchDialogFragment")) != null && supportFragmentManager != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                            fragmentTransactionBeginTransaction.hide(fragmentFindFragmentByTag);
                            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        }
                    }
                });
            }
            SearchNestedLayout searchNestedLayout3 = this.c;
            if (searchNestedLayout3 != null) {
                searchNestedLayout3.LIZ(true, true);
            }
        }
    }

    public final void uV() {
        View view = getView();
        if (view != null) {
            view.setFocusableInTouchMode(true);
        }
        View view2 = getView();
        if (view2 != null) {
            view2.requestFocus();
        }
        View view3 = getView();
        if (view3 != null) {
            view3.setOnKeyListener(new View.OnKeyListener() { // from class: X.0hgn
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view4, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        C1217880hgl.LIZIZ(this.a.getActivity());
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    public final void vV() {
        int iIntValue;
        InterfaceC1217640hgN interfaceC1217640hgN;
        ActivityResultCaller activityResultCaller = this.k;
        ViewGroup.LayoutParams layoutParams = null;
        if (activityResultCaller instanceof InterfaceC1217870hgk) {
            NestedScrollingChildFrameLayout nestedScrollingChildFrameLayout = this.j;
            if (nestedScrollingChildFrameLayout != null) {
                Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.GetScrollingView");
                nestedScrollingChildFrameLayout.setGetScrollingView((InterfaceC1217870hgk) activityResultCaller);
            }
            ActivityResultCaller activityResultCaller2 = this.k;
            Intrinsics.checkNotNull(activityResultCaller2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.GetScrollingView");
            InterfaceC1217870hgk interfaceC1217870hgk = (InterfaceC1217870hgk) activityResultCaller2;
            NestedScrollingChildFrameLayout nestedScrollingChildFrameLayout2 = this.j;
            if (nestedScrollingChildFrameLayout2 != null) {
                interfaceC1217640hgN = nestedScrollingChildFrameLayout2.getiDispatchNestedPreFling();
            } else {
                interfaceC1217640hgN = null;
            }
            interfaceC1217870hgk.rg(interfaceC1217640hgN);
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            if (layoutParams2 != null) {
                Function0<Integer> function0 = this.f9485m;
                if (function0 != null) {
                    iIntValue = function0.invoke().intValue();
                } else {
                    iIntValue = 0;
                }
                layoutParams2.height = iIntValue;
                layoutParams = layoutParams2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
        View view = this.f;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 237));
        }
        FragmentActivity activity = getActivity();
        Fragment fragment = this.k;
        if (fragment != null && activity != null && !activity.isFinishing()) {
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.d_f, fragment, "contentFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            if (fragment instanceof C1217580hgH) {
                ((C1217580hgH) fragment).r = this.q;
            }
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(this.l);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void XH(boolean z) {
        OnShowHeightChangeListener.DefaultImpls.onFullScreenChange(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!isHidden()) {
            uV();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        ViewGroup viewGroup;
        int iIntValue;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        if (i != this.r) {
            this.r = i;
            if (C899050Z8q.LIZ && getContext() != null && (viewGroup = this.d) != null) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams != null) {
                    Function0<Integer> function0 = this.f9485m;
                    if (function0 != null) {
                        iIntValue = function0.invoke().intValue();
                    } else {
                        iIntValue = 0;
                    }
                    layoutParams.height = iIntValue;
                } else {
                    layoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void onShowHeightChange(float f, float f2) {
        float f3 = (f * 1.0f) / f2;
        if (f3 < 0.0f) {
            return;
        }
        Object objEvaluate = ((ArgbEvaluator) this.n.getValue()).evaluate(f3, Integer.valueOf(((Number) this.p.getValue()).intValue()), Integer.valueOf(((Number) this.o.getValue()).intValue()));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objEvaluate).intValue();
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(iIntValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        this.c = (SearchNestedLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_layout);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dxg);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f1m);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eny);
        NestedScrollingChildFrameLayout nestedScrollingChildFrameLayout = (NestedScrollingChildFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_f);
        this.j = nestedScrollingChildFrameLayout;
        if (nestedScrollingChildFrameLayout != null) {
            nestedScrollingChildFrameLayout.setNestedScrollingParent(this.c);
        }
        vV();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f1m), new View.OnClickListener() { // from class: X.04iq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1217704iq.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1217704iq viewOnClickListenerC1217704iq, View view2) {
                String simpleName;
                viewOnClickListenerC1217704iq.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1217704iq.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.SearchDialogFragment$initView$1", "com_ss_android_ugc_aweme_discover_ui_SearchDialogFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._31__res_0x7f0ac2d0);
        show();
        this.r = getResources().getConfiguration().orientation;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3006, viewGroup, false);
    }
}
