package com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal;

import X.C14HE;
import X.C1660260tCH;
import X.C1662890tGW;
import X.C506900JnZ;
import X.InterfaceC1663450tHQ;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class ScaleTranslateVHPresenter extends CommonVHPresenter {
    public boolean p;
    public FeedItemFragmentVM q;
    public final View r;

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660310tCM
    public final String getTag() {
        return "ScaleTranslateVHPresenter";
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
    }

    public float LJIIJ() {
        int i = this.k.LJJIIJ;
        if (i <= 0) {
            i = C14HE.LJIJI;
        }
        return (i / 2.0f) + StatusBarUtil.getStatusBarHeight();
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        super.LIZLLL(z);
        LJIIJJI(false);
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        MutableLiveData<InterfaceC1663450tHQ> mutableLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.q;
        if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.D6) != null) {
            mutableLiveData.getValue();
        }
    }

    public final void LJIIJJI(boolean z) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        if (z) {
            LJIIIZ(1.0f, 0.0f, 300L);
            return;
        }
        AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(146);
        View view = this.r;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        View view2 = this.r;
        if (view2 != null) {
            aFLambdaS356S0000000_4.invoke(view2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleTranslateVHPresenter(C1662890tGW vhContext, int i) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, i);
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        MutableLiveData<InterfaceC1663450tHQ> mutableLiveData;
        Intrinsics.checkNotNullParameter(struct, "struct");
        Fragment feedItemFragment = this.k.getFeedItemFragment();
        if (feedItemFragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) CommonUtilsKt.LJJIJIIJIL(FeedItemFragmentVM.class, feedItemFragment);
        this.q = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.D6) != null) {
            mutableLiveData.observe(feedItemFragment, new C506900JnZ(new ALambdaS917S0100000_33(this, 120)));
        }
    }

    public final void LJIIIZ(float f, float f2, long j) {
        C1660260tCH.LIZ(this, "doPhotoScale").LIZLLL();
        View view = this.r;
        if (view == null) {
            return;
        }
        if (view.getScaleX() == f && view.getScaleY() == f && view.getTranslationY() == f2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ViewPropertyAnimator listener = view.animate().scaleX(f).scaleY(f).translationY(f2).setListener(new AnimatorListenerAdapter() { // from class: X.0tHN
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
