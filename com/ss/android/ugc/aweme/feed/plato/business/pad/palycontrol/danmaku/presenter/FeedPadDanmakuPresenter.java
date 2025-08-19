package com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.danmaku.presenter;

import X.C10G3;
import X.C1227850hwq;
import X.C1656390t62;
import X.C1681970tlI;
import X.C1694320u5D;
import X.C2284808qZ;
import X.C2396821IlR;
import X.InterfaceC1297170jke;
import X.InterfaceC831630Wd4;
import X.InterpolatorC836940Wld;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import Y.AObserverS263S0100000_33;
import Y.AObserverS397S0200000_33;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.business.tab.IPadBottomTabService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedPadDanmakuPresenter extends FeedKtAsyncPresenter {
    public ValueAnimator q;
    public ValueAnimator r;
    public C1656390t62 s;

    /* renamed from: t, reason: collision with root package name */
    public ConstraintLayout f9990t;
    public final String u = "pad";
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(296));

    public final void LJJJJZ() {
        ConstraintLayout constraintLayout = this.f9990t;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
    }

    public final boolean LJJJJLI() {
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        LJJIZ().getClass();
        return iDanmakuServiceLIZ.v0(LJJIZ().getAweme());
    }

    public final boolean LJJJLIIL() {
        if (!(getQContext().activity() instanceof IMainActivity)) {
            return false;
        }
        IPadBottomTabService.Companion companion = IPadBottomTabService.LIZ;
        if (companion.getInstance().LIZ(getQContext().activity()) != 4 && companion.getInstance().LIZ(getQContext().activity()) != 3) {
            return false;
        }
        return true;
    }

    public final void LJJL() {
        String aid;
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        String str = this.u;
        Aweme aweme = LJJIZ().getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (iDanmakuServiceLIZ.T(str, aid) && LJJJJLI() && !LJJJLIIL()) {
            LJJJZ();
            ConstraintLayout constraintLayout = this.f9990t;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
                return;
            }
            return;
        }
        LJJJJLL(false);
        LJJJJZ();
    }

    public final void LJJJZ() {
        if (getQuery().LJIIJ(R.id.swg).LJIIZILJ()) {
            return;
        }
        getQuery().LJJ(new ALambdaS835S0100000_4(this, 265));
        if (this.r == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.r = valueAnimatorOfFloat;
            LJJJLL(0, valueAnimatorOfFloat);
        }
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            getQuery().LJIIJ(R.id.swg).LJJIFFI(valueAnimator);
        }
    }

    public final void LJJJJLL(boolean z) {
        if (!getQuery().LJIIJ(R.id.swg).LJIIZILJ()) {
            return;
        }
        if (z) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            iDanmakuServiceLIZ.X(LJJIZ().getAweme(), this.u, LJJIZ().getEventType(), "danmaku_pub", null, false, true);
            if (this.q == null) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                this.q = valueAnimatorOfFloat;
                LJJJLL(1, valueAnimatorOfFloat);
            }
            ValueAnimator valueAnimator = this.q;
            if (valueAnimator != null) {
                getQuery().LJIIJ(R.id.swg).LJJIFFI(valueAnimator);
                return;
            }
            return;
        }
        getQuery().LJIIJ(R.id.swg).LJJIJLIJ(8);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C10G3 c10g3 = C10G3.LIZIZ;
        QContext qContext = getQContext();
        String eventType = LJJIZ().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c10g3.LIZLLL(qContext, fragment, eventType, false, new ALambdaS903S0100000_19(this, 460));
        if (LJJJLIIL()) {
            LJJJJLL(false);
            LJJJJZ();
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        InterfaceC831630Wd4 interfaceC831630Wd4B0 = iDanmakuServiceLIZ.b0(this.u);
        if (interfaceC831630Wd4B0 != null) {
            interfaceC831630Wd4B0.LJIIIZ(getQContext().lifecycleOwner(), new AObserverS397S0200000_33(interfaceC831630Wd4B0, this, 4), false);
        }
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).b.observe(getQContext().lifecycleOwner(), new AObserverS263S0100000_33(this, 113));
        if (C2396821IlR.LIZIZ.LJJIFFI() && (getQContext().activity() instanceof IMainActivity)) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq(fragment);
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0uHc
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    this.LIZ.LJJL();
                }
            };
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
            MutableLiveData<C1681970tlI> mutableLiveDataLJJIII = IPadMultiScreenDelegate.INSTANCE.LJJIII(getQContext().activity());
            if (mutableLiveDataLJJIII != null) {
                mutableLiveDataLJJIII.observe(getQContext().lifecycleOwner(), new C2284808qZ(new ALambdaS917S0100000_33(this, 286)));
            }
            ((C1694320u5D) ViewModelProviders.of(getQContext().activity()).get(C1694320u5D.class)).a.observe(getQContext().lifecycleOwner(), new C2284808qZ(new ALambdaS917S0100000_33(this, 287)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        C1656390t62 c1656390t62;
        Aweme aweme = LJJIZ().getAweme();
        if (aweme == null) {
            return;
        }
        if (this.s == null) {
            Activity activityIfNecessary = ActivityUtil.getActivityIfNecessary(getQContext().context());
            if (activityIfNecessary != null && (activityIfNecessary instanceof FragmentActivity)) {
                c1656390t62 = (C1656390t62) ViewModelProviders.of((FragmentActivity) activityIfNecessary).get(C1656390t62.class);
            } else {
                c1656390t62 = null;
            }
            this.s = c1656390t62;
        }
        this.f9990t = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ep3);
        View view = getView();
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swg);
        if (constraintLayout != null) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            if (!iDanmakuServiceLIZ.T(this.u, aweme.getAid()) || !LJJJJLI()) {
                LJJJJLL(false);
                LJJJJZ();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS6S0300000_4(constraintLayout, this, aweme, 33));
        }
        if (LJJJLIIL()) {
            LJJJJLL(false);
            LJJJJZ();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS18S0200000_4(aweme, this, 153));
        }
    }

    public final void LJJJLL(final int i, ValueAnimator valueAnimator) {
        final View viewLJJIJIL = getQuery().LJIIJ(R.id.swg).LJJIJIL();
        if (valueAnimator != null) {
            valueAnimator.setDuration(100L);
            valueAnimator.setInterpolator(new InterpolatorC836940Wld(0.25f, 0.1f, 0.25f, 1.0f));
            valueAnimator.addUpdateListener(new AUListenerS211S0200000_4(viewLJJIJIL, this, 11));
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.08Ep
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ALog.d("FeedKtAsyncPresenter", "onAnimationEnd is called");
                    if (i == 1) {
                        viewLJJIJIL.setVisibility(8);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAnimationStart is called, animatorType=");
                    sb.append(i);
                    ALog.d("FeedKtAsyncPresenter", StringBuilderCache.release(sb));
                    if (i == 0) {
                        viewLJJIJIL.setVisibility(0);
                    }
                }
            });
        }
    }
}
