package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import X.C1670160tSF;
import X.C1692570u2O;
import X.C1692690u2a;
import X.C1692890u2u;
import X.C2305108tq;
import X.C960800b07;
import X.InterpolatorC1218690hi4;
import Y.AObserverS263S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.payment.qmodule.FeedBlurCoverModule;
import com.ss.android.ugc.aweme.payment.qmodule.payment.FeedPaymentBlockModuleV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedPaymentBlockPresenterV2 extends C1692570u2O {
    public View E;
    public DuxTextView F;
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 821));
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 612));

    @Override // X.C1692570u2O, com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIZ() {
        super.LJJIZ();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 822));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJIL() {
        super.LJJJIL();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 819));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJ() {
        super.LJJJJ();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 820));
        ((LinkedHashMap) ((C1692890u2u) this.G.getValue()).LJFF).clear();
    }

    public final void LJJL() {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVMLJJJJI;
        QLiveData<Boolean> qLiveData2;
        View view = this.E;
        if (view != null && !ViewExtensionsKt.isVisibile(view)) {
            return;
        }
        int i = C2305108tq.LIZ;
        if (C2305108tq.LIZ(this.h) && (feedItemFragmentVMLJJJJI = LJJJJI()) != null && (qLiveData2 = feedItemFragmentVMLJJJJI.S5) != null) {
            qLiveData2.postValue(Boolean.FALSE);
        }
        FeedItemFragmentVM feedItemFragmentVMLJJJJI2 = LJJJJI();
        if (feedItemFragmentVMLJJJJI2 != null && (qLiveData = feedItemFragmentVMLJJJJI2.U5) != null) {
            qLiveData.postValue(Boolean.FALSE);
        }
        InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
        View view2 = this.E;
        Intrinsics.checkNotNull(view2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0u2W
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ALog.i("FeedPaymentBlockPresenterV2", "隐藏付费阻断UI");
                View view3 = this.a.E;
                if (view3 != null) {
                    ViewExtensionsKt.makeGone(view3);
                }
            }
        });
        animatorSet.start();
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVMLJJJJI;
        QLiveData<Integer> qLiveData;
        super.LJJIJLIJ(fragment);
        if (ViewLeakFixV3.LIZ() && fragment != null && (feedItemFragmentVMLJJJJI = LJJJJI()) != null && (qLiveData = feedItemFragmentVMLJJJJI.f) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 149));
        }
    }

    @Override // X.C1692570u2O, com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        FeedItemFragmentVM feedItemFragmentVMLJJJJI;
        QLiveData<Integer> qLiveData;
        super.LJJJ(videoItemParams);
        View viewLJJIJIL = getQuery().LJJIJIL();
        if (viewLJJIJIL != null) {
            ViewExtensionsKt.makeGone(viewLJJIJIL);
        } else {
            viewLJJIJIL = null;
        }
        this.E = viewLJJIJIL;
        this.F = (DuxTextView) getQuery().LJIIJ(R.id.s6s).LJJIJL();
        if (!ViewLeakFixV3.LIZ() && (feedItemFragmentVMLJJJJI = LJJJJI()) != null && (qLiveData = feedItemFragmentVMLJJJJI.f) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS263S0100000_33(this, 150));
        }
    }

    @Override // X.C1692570u2O, X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ) {
            Aweme aweme = this.h;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!TextUtils.isEmpty(aid)) {
                String str = params.LIZIZ;
                Aweme aweme2 = this.h;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                if (TextUtils.equals(str, aid2)) {
                    getQContext().getUiManager().setVisibility(FeedPaymentBlockModuleV2.class, 8);
                    LJJL();
                    getQContext().getUiManager().setVisibility(FeedBlurCoverModule.class, 8);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJLL(boolean z, Aweme aweme, C960800b07 params) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        LJJL();
        if (C2305108tq.LIZ(aweme)) {
            IInterceptVideoPlay iInterceptVideoPlay = C1692690u2a.LIZ;
            String mEventType = this.i;
            Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
            C1692690u2a.LIZ(getQContext().activity(), mEventType, aweme.getAid());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0293  */
    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZ(boolean r20, com.ss.android.ugc.aweme.feed.model.Aweme r21, X.C1684710tpi r22, java.lang.Boolean r23, java.lang.Boolean r24) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentBlockPresenterV2.LJJJJZ(boolean, com.ss.android.ugc.aweme.feed.model.Aweme, X.0tpi, java.lang.Boolean, java.lang.Boolean):void");
    }
}
