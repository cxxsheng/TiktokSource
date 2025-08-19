package com.bytedance.android.window.shop.home.presenter;

import X.C0OE7;
import X.C595910NIs;
import X.C610970Nr2;
import X.C612090Nsq;
import X.C612510NtW;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StatusBarFontTool;
import com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter;
import com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandBehavior;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import com.bytedance.android.window.shop.repository.header.utils.WindowHeaderStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class ECWindowCroppedStyleRootPresenterV2 extends AbsECWindowPresenter implements ByteXGenericLifecycleObserver {
    public ImmersionBar k;
    public final C612090Nsq h = new IECFeedControllerPresenter() { // from class: X.0Nsq
        @Override // com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter
        public final LifecycleOwner LIZLLL() {
            return this.LIZLLL.d0();
        }

        @Override // com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter
        public final boolean LJ() {
            return this.LIZLLL.b0();
        }

        @Override // com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter
        public final boolean LJFF() {
            return this.LIZLLL.isFullScreen();
        }

        @Override // com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter
        public final Context LIZIZ() {
            return this.LIZLLL.getQContext().context();
        }

        @Override // com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter
        public final C983203m7 LIZJ() {
            return this.LIZLLL.a0().e;
        }
    };
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 652));
    public final C610970Nr2 j = new C0OE7() { // from class: X.0Nr2
        @Override // X.C0OE7
        public final boolean LIZJ() {
            return true;
        }

        @Override // X.C0OE7
        public final void LIZLLL() {
        }

        @Override // X.C0OE7
        public final long LJFF() {
            return 200L;
        }

        @Override // X.C0OE7
        public final void LJ() {
            this.LIZ.T();
        }

        @Override // X.C0OE7
        public final int LIZ() {
            return this.LIZ.W() / 2;
        }

        @Override // X.C0OE7
        public final void LIZIZ(int i) {
            this.LIZ.a0().z.setValue(Integer.valueOf(i));
        }

        @Override // X.C0OE7
        public final void onRelease(int i) {
            if (i > ((int) (this.LIZ.W() * 1.35f))) {
                this.LIZ.T();
            }
        }
    };
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 138));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        boolean statusBarDarkFont = a0().i.getStatusBarDarkFont();
        QContext qContext = getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        StatusBarFontTool.INSTANCE.trySetStatusBar(fragmentActivityFindFragmentActivity, fragmentActivityFindFragmentActivity.getWindow(), statusBarDarkFont);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Unit unit;
        super.onUnBind();
        C612090Nsq c612090Nsq = this.h;
        c612090Nsq.LIZJ().removeObserver((Observer) c612090Nsq.LIZIZ.getValue());
        c612090Nsq.LIZLLL().getLifecycle().removeObserver((LifecycleObserver) c612090Nsq.LIZJ.getValue());
        d0().getLifecycle().removeObserver(this);
        try {
            ImmersionBar immersionBar = this.k;
            if (immersionBar != null) {
                immersionBar.destroy();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.hom.pre.ECWindowCroppedStyleRootPresenterV2", "ounbi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.k = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FragmentManager childFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentManager childFragmentManager2;
        FragmentTransaction fragmentTransactionBeginTransaction2;
        FragmentManager childFragmentManager3;
        FragmentTransaction fragmentTransactionBeginTransaction3;
        CoordinatorLayout.LayoutParams layoutParams;
        CoordinatorLayout.Behavior behavior;
        DialogFragment dialogFragment;
        Object objCreateFailure;
        LIZ();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getQuery().find(R.id.g38).view(), new View.OnTouchListener() { // from class: X.0Nst
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return false;
            }
        });
        getQuery().find(R.id.g38).invisible();
        a0().k.LIZIZ(d0(), new AObjectS152S0100000_14(this, 310), true);
        a0().k.LIZIZ(d0(), new AObjectS152S0100000_14(this, 311), true);
        a0().w.LIZIZ(d0(), new AObjectS152S0100000_14(this, 312), false);
        a0().e.observe(d0(), new AObjectS152S0100000_14(this, 309));
        Fragment fragmentUniqueFragment = ECQuickUtilKt.uniqueFragment(getQContext(), ECWindowDialogFragment.class);
        ViewGroup.LayoutParams layoutParams2 = null;
        if ((fragmentUniqueFragment instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentUniqueFragment) != null) {
            try {
                objCreateFailure = ImmersionBar.with(dialogFragment);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.hom.pre.ECWindowCroppedStyleRootPresenterV2", "obi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            this.k = (ImmersionBar) objCreateFailure;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g9__res_0x7f0a32ae);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 968));
        }
        View view = getView();
        while (true) {
            if (view != null) {
                View viewLIZ = C612510NtW.LIZ(f0(), AFLambdaS365S0000000_12.get$arr$(70));
                if (viewLIZ != null) {
                    layoutParams2 = viewLIZ.getLayoutParams();
                    break;
                }
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                } else {
                    view = (View) parent;
                }
            } else {
                break;
            }
        }
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null && (behavior = layoutParams.getBehavior()) != null && (behavior instanceof ECWindowOverScrollExpandBehavior)) {
            ((ECWindowOverScrollExpandBehavior) behavior).setExpandController(this.j);
        }
        d0().getLifecycle().addObserver(this);
        Fragment fragmentUniqueFragment2 = ECQuickUtilKt.uniqueFragment(getQContext(), ECWindowDialogFragment.class);
        if (fragmentUniqueFragment2 != null && (childFragmentManager3 = fragmentUniqueFragment2.getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction3 = childFragmentManager3.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction3.replace(R.id.ha7, new C595910NIs(), String.valueOf(WindowHeaderStrategy.ONLY_SHOW_IN_FULLSCREEN.getStrategy()));
            fragmentTransactionBeginTransaction3.commit();
        }
        Fragment fragmentUniqueFragment3 = ECQuickUtilKt.uniqueFragment(getQContext(), ECWindowDialogFragment.class);
        if (fragmentUniqueFragment3 != null && (childFragmentManager2 = fragmentUniqueFragment3.getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction2 = childFragmentManager2.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction2.replace(R.id.g37, new C595910NIs(), String.valueOf(WindowHeaderStrategy.ONLY_SHOW_IN_SPLIT.getStrategy()));
            fragmentTransactionBeginTransaction2.commit();
        }
        Fragment fragmentUniqueFragment4 = ECQuickUtilKt.uniqueFragment(getQContext(), ECWindowDialogFragment.class);
        if (fragmentUniqueFragment4 != null && (childFragmentManager = fragmentUniqueFragment4.getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.replace(R.id.ha4, new C595910NIs(), String.valueOf(WindowHeaderStrategy.ALWAYS_SHOWING.getStrategy()));
            fragmentTransactionBeginTransaction.commit();
        }
    }
}
