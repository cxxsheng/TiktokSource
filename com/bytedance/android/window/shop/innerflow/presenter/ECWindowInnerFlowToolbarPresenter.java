package com.bytedance.android.window.shop.innerflow.presenter;

import X.C06TT;
import X.C0XNL;
import X.C357750Dta;
import X.C609040Nnv;
import Y.ACListenerS51S0100000_14;
import Y.AObjectS147S0100000_7;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StatusBarFontTool;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowToolbarPresenter extends QPresenter implements View.OnClickListener, LifecycleEventObserver {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 796));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 795));
    public final AObjectS147S0100000_7 c = new AObjectS147S0100000_7(this, 150);
    public C357750Dta d;

    public final ECWindowInnerFlowViewModel U() {
        return (ECWindowInnerFlowViewModel) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        U().c.removeObserver(this.c);
        ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().removeObserver(this);
        super.onUnBind();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            T(this, view);
        } else {
            OperateMonitor.onClick(view, ECWindowInnerFlowToolbarPresenter.class.getName());
            T(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        QContext qContext = getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        StatusBarFontTool.INSTANCE.trySetStatusBar(fragmentActivityFindFragmentActivity, fragmentActivityFindFragmentActivity.getWindow(), true);
        View view = getQuery().find(R.id.g48).view();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = StatusBarUtils.getStatusBarHeight(view.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.g6u).view(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.b.getValue(), new ACListenerS51S0100000_14(this, 36));
        U().c.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), this.c);
        ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().addObserver(this);
        ECWindowInnerFlowViewModel innerFlowViewModel = U();
        Intrinsics.checkNotNullParameter(innerFlowViewModel, "innerFlowViewModel");
        innerFlowViewModel.doEventAction("show_product_flow", C609040Nnv.LIZIZ(innerFlowViewModel), new Pair[0]);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != Lifecycle.Event.ON_RESUME) {
            return;
        }
        U().Zk1();
    }

    public static void T(ECWindowInnerFlowToolbarPresenter eCWindowInnerFlowToolbarPresenter, View v) {
        eCWindowInnerFlowToolbarPresenter.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C06TT.LIZ(v.getId()) && v.getId() == R.id.g6u) {
            C609040Nnv.LIZLLL(eCWindowInnerFlowToolbarPresenter.U(), "close", new Pair[0]);
            QContext qContext = eCWindowInnerFlowToolbarPresenter.getQContext();
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
            if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                fragmentActivityFindFragmentActivity = qContext.activity();
            }
            fragmentActivityFindFragmentActivity.finish();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + eCWindowInnerFlowToolbarPresenter.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.pre.ECWindowInnerFlowToolbarPresenter", "com_bytedance_android_window_shop_innerflow_presenter_ECWindowInnerFlowToolbarPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
