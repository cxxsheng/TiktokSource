package com.ss.android.ugc.aweme.horizon.holder.lynx;

import X.C1171204bL;
import X.C1662890tGW;
import X.InterfaceC1663450tHQ;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LynxScalePresenter extends CommonVHPresenter {
    public boolean p;
    public final HunterContainerView q;
    public FeedItemFragmentVM r;

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        super.LIZLLL(z);
        LJIIJJI(false);
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        MutableLiveData<InterfaceC1663450tHQ> mutableLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.r;
        if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.D6) != null) {
            mutableLiveData.getValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxScalePresenter(C1662890tGW vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.q = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.kwb);
    }

    public final void LJIIJ(String str) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[aid:");
        Aweme aweme = this.k.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", pos=");
        sb.append(this.h + 1);
        sb.append("] ");
        sb.append(str);
        ALog.i("ScaleTransVHNew", StringBuilderCache.release(sb));
    }

    public final void LJIIJJI(boolean z) {
        if (z) {
            LJIIIZ(1.0f, 0.0f, 300L);
            return;
        }
        this.q.animate().cancel();
        this.q.setTranslationY(0.0f);
        this.q.setScaleX(1.0f);
        this.q.setScaleY(1.0f);
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        Object objCreateFailure;
        MutableLiveData<InterfaceC1663450tHQ> mutableLiveData;
        Intrinsics.checkNotNullParameter(struct, "struct");
        Fragment feedItemFragment = this.k.getFeedItemFragment();
        if (feedItemFragment == null) {
            return;
        }
        try {
            objCreateFailure = (FeedItemFragmentVM) ViewModelProviders.of(feedItemFragment).get(FeedItemFragmentVM.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hor.hol.ly.lyn103", "obi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) objCreateFailure;
        this.r = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.D6) != null) {
            mutableLiveData.observe(feedItemFragment, new C1171204bL(new ALambdaS917S0100000_33(this, 315)));
        }
    }

    public final void LJIIIZ(float f, float f2, long j) {
        this.q.animate().cancel();
        ViewPropertyAnimator listener = this.q.animate().scaleX(f).scaleY(f).translationY(f2).setListener(new AnimatorListenerAdapter() { // from class: X.0tHO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                this.a.p = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.p = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.p = true;
            }
        });
        Intrinsics.checkNotNullExpressionValue(listener, "setListener(...)");
        listener.setDuration(j);
        listener.start();
    }
}
