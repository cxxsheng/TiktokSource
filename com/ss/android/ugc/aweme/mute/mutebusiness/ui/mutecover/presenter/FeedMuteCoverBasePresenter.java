package com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter;

import X.AbstractC1321470kNq;
import X.C1348700l5l;
import X.C2236511CYs;
import X.C2250151CvS;
import X.C2250231Cva;
import X.C2250241Cvb;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS183S0100000_48;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mute.mutebusiness.experiment.MuteShowRemindOpt;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteRemindManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverBasePresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public abstract class FeedMuteCoverBasePresenter extends C1348700l5l {
    public Animator A;
    public Animator B;
    public C2250231Cva C;
    public final boolean u;
    public volatile int v;
    public FeedItemFragmentVM w;
    public final int x = 8000;
    public final C2250151CvS y = new AbstractC1321470kNq<String>() { // from class: X.1CvS
        @Override // X.AbstractC1321470kNq
        public final void LIZ(String str) {
            String data = str;
            Intrinsics.checkNotNullParameter(data, "data");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livedata is ");
            sb.append(data);
            sb.append(" and remind style is ");
            sb.append(this.a.v);
            sb.append(" and presenter is ");
            sb.append(this.a.hashCode());
            ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
            this.a.LJJJJJL(data);
        }
    };
    public final AObjectS183S0100000_48 z = new AObjectS183S0100000_48(this, 57);

    public abstract boolean LJJJJI();

    public void LJJJJIZL() {
    }

    @Override // X.C1348700l5l
    public void LJJIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on mute cover presenter async unbind and presenter is ");
        sb.append(hashCode());
        ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
        if (ViewLeakFixV3.LIZ()) {
            C2250231Cva c2250231Cva = this.C;
            if (c2250231Cva != null) {
                c2250231Cva.LIZ();
            }
            this.C = null;
            return;
        }
        EventBusWrapper.unregister(this);
    }

    public final float LJJJIL() {
        TextView textView = (TextView) getQuery().LJIIJ(R.id.rvu).LJJIJIL();
        return (textView.getPaint().measureText(textView.getText().toString()) + getQuery().LJIIJ(R.id.rvx).LJJIJIL().getPaddingEnd()) - ((getQuery().LJIIJ(R.id.rvr).LJJIJIL().getWidth() - getQuery().LJIIJ(R.id.rvo).LJJIJIL().getWidth()) / 2);
    }

    public final void LJJJJLL() {
        float fDip2Px;
        if (this.v == 2) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvx).LJJIJIL(), "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvo).LJJIJIL(), "scaleX", 0.8f, 1.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvo).LJJIJIL(), "scaleY", 0.8f, 1.0f);
            objectAnimatorOfFloat3.setDuration(300L);
            C2236511CYs.LIZ.getClass();
            if (C2236511CYs.LIZ()) {
                fDip2Px = LJJJIL();
            } else {
                Context context = getQuery().LJIIJ(R.id.rvo).LJJIJIL().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                fDip2Px = UIUtils.dip2Px(context, 49.5f);
            }
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvr).LJJIJIL(), "translationX", -fDip2Px, 0.0f);
            objectAnimatorOfFloat4.setDuration(300L);
            objectAnimatorOfFloat4.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
            getQuery().LJIIJ(R.id.rvp).LJJIJLIJ(0);
            getQuery().LJIIJ(R.id.rvp).LIZJ(0.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvp).LJJIJIL(), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat5.setDuration(250L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat, objectAnimatorOfFloat5);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1CvT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getQuery().LJIIJ(R.id.rvx).LJJIJLIJ(4);
                    this.a.v = 1;
                }
            });
            getQuery().LJJ(new ALambdaS879S0100000_48(animatorSet, 364));
        }
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        LJJJJIZL();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CvS] */
    public FeedMuteCoverBasePresenter(boolean z) {
        this.u = z;
    }

    public final void LJJJJ(boolean z) {
        int i;
        if (this.u) {
            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.rvq);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            asyncQueryLJIIJ.LJJIJLIJ(i);
        }
    }

    @Override // X.C1348700l5l
    public void LJJIJLIJ(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        if (fragment != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observe view model and presenter is ");
            sb.append(hashCode());
            ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
            this.w = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
            if (((Boolean) MuteShowRemindOpt.LIZ.getValue()).booleanValue()) {
                FeedItemFragmentVM feedItemFragmentVM = this.w;
                if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.T4) != null) {
                    qLiveData2.observe(fragment, this.z);
                    return;
                }
                return;
            }
            FeedItemFragmentVM feedItemFragmentVM2 = this.w;
            if (feedItemFragmentVM2 == null || (qLiveData = feedItemFragmentVM2.T4) == null) {
                return;
            }
            qLiveData.observe(fragment, this.y);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJJJJJL(String str) {
        float fDip2Px;
        switch (str.hashCode()) {
            case -1413531289:
                if (str.equals("fade_out_icon_and_text")) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvx).LJJIJIL(), "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat.setDuration(250L);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvu).LJJIJIL(), "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat2.setDuration(100L);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvo).LJJIJIL(), "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat3.setDuration(250L);
                    C2236511CYs.LIZ.getClass();
                    if (C2236511CYs.LIZ()) {
                        fDip2Px = LJJJIL();
                    } else {
                        Context context = getQuery().LJIIJ(R.id.rvo).LJJIJIL().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        fDip2Px = UIUtils.dip2Px(context, 49.5f);
                    }
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvr).LJJIJIL(), "translationX", -fDip2Px, 0.0f);
                    objectAnimatorOfFloat4.setDuration(250L);
                    objectAnimatorOfFloat4.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1CvQ
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.getQuery().LJIIJ(R.id.rvx).LJJIJLIJ(4);
                            this.a.getQuery().LJIIJ(R.id.rvo).LJJIJLIJ(4);
                            this.a.getQuery().LJIIJ(R.id.rvp).LJJIJLIJ(4);
                            this.a.getQuery().LJIIJ(R.id.rvr).LJJIJLIJ(4);
                            this.a.v = 0;
                            this.a.LJJJJ(false);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fade out icon and text for presenter ");
                            sb.append(this.a.hashCode());
                            ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
                        }
                    });
                    getQuery().LJJ(new ALambdaS573S0200000_48(this, animatorSet, 60));
                    this.B = animatorSet;
                    break;
                }
                break;
            case -1105593197:
                if (str.equals("show_mute_cover")) {
                    LJJJJL(this, false);
                    break;
                }
                break;
            case -1091421752:
                if (str.equals("fade_in")) {
                    LJJJJL(this, true);
                    break;
                }
                break;
            case 1086003932:
                if (str.equals("fade_out_single_icon")) {
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvo).LJJIJIL(), "alpha", 1.0f, 0.0f);
                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvp).LJJIJIL(), "alpha", 1.0f, 0.0f);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.setDuration(250L);
                    animatorSet2.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.1CvR
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.getQuery().LJIIJ(R.id.rvx).LJJIJLIJ(4);
                            this.a.getQuery().LJIIJ(R.id.rvo).LJJIJLIJ(4);
                            this.a.getQuery().LJIIJ(R.id.rvp).LJJIJLIJ(4);
                            this.a.getQuery().LJIIJ(R.id.rvr).LJJIJLIJ(4);
                            this.a.v = 0;
                            this.a.LJJJJ(false);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fade out single icon for presenter ");
                            sb.append(this.a.hashCode());
                            ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
                        }
                    });
                    getQuery().LJJ(new ALambdaS573S0200000_48(this, animatorSet2, 61));
                    this.A = animatorSet2;
                    break;
                }
                break;
        }
    }

    public void LJJJJLI(final boolean z) {
        float fDip2Px;
        if (this.v == 1) {
            if (!getQuery().LJIIJ(R.id.rvx).LJIIZILJ()) {
                getQuery().LJIIJ(R.id.rvx).LIZJ(0.0f);
                getQuery().LJIIJ(R.id.rvu).LIZJ(0.0f);
                getQuery().LJIIJ(R.id.rvx).LJJIJLIJ(0);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvx).LJJIJIL(), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvu).LJJIJIL(), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setStartDelay(50L);
            objectAnimatorOfFloat2.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvo).LJJIJIL(), "scaleX", 1.0f, 0.8f);
            objectAnimatorOfFloat3.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvo).LJJIJIL(), "scaleY", 1.0f, 0.8f);
            objectAnimatorOfFloat4.setDuration(300L);
            C2236511CYs.LIZ.getClass();
            if (C2236511CYs.LIZ()) {
                fDip2Px = LJJJIL();
            } else {
                Context context = getQuery().LJIIJ(R.id.rvo).LJJIJIL().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                fDip2Px = UIUtils.dip2Px(context, 49.5f);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvr).LJJIJIL(), "translationX", 0.0f, -fDip2Px);
            objectAnimatorOfFloat5.setDuration(300L);
            objectAnimatorOfFloat5.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(getQuery().LJIIJ(R.id.rvp).LJJIJIL(), "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat6.setDuration(250L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat6);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1CvP
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.v = 2;
                    if (z) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "FeedMuteCoverBasePresenter$spreadOut$1$1_onAnimationEnd");
                        final FeedMuteCoverBasePresenter feedMuteCoverBasePresenter = this.a;
                        Runnable runnable = new Runnable() { // from class: X.1CvW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                feedMuteCoverBasePresenter.LJJJJLL();
                            }
                        };
                        int i = feedMuteCoverBasePresenter.x;
                        if (i <= 0) {
                            i = 8000;
                        }
                        transmitHandler.postDelayed(runnable, i);
                    }
                    this.a.getQuery().LJIIJ(R.id.rvp).LJJIJLIJ(4);
                    this.a.getQuery().LJIIJ(R.id.rvp).LIZJ(1.0f);
                }
            });
            getQuery().LJJ(new ALambdaS879S0100000_48(animatorSet, 363));
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        String aid;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on async bind for presenter ");
        sb.append(hashCode());
        sb.append(" and aweme is ");
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
        if (ViewLeakFixV3.LIZ()) {
            C2250231Cva c2250231Cva = this.C;
            if (c2250231Cva != null) {
                c2250231Cva.LIZ();
            }
            this.C = C2250241Cvb.LIZ(this, this.g.feedItemFragment);
        } else {
            EventBusWrapper.register(this);
        }
        if (this.u) {
            getQuery().LJIIJ(R.id.rvq).LJFF(new ACListenerS42S0100000_4(this, 441));
        }
    }

    public static void LJJJJL(final FeedMuteCoverBasePresenter feedMuteCoverBasePresenter, final boolean z) {
        Integer numValueOf;
        long j;
        if (feedMuteCoverBasePresenter.LJJJJI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("should spread is ");
            sb.append(z);
            sb.append(" and remind style is ");
            sb.append(feedMuteCoverBasePresenter.v);
            sb.append(" and presenter is ");
            sb.append(feedMuteCoverBasePresenter.hashCode());
            sb.append(", mute cover view is ");
            View viewLJJIJL = feedMuteCoverBasePresenter.getQuery().LJIIJ(R.id.rvo).LJJIJL();
            if (viewLJJIJL != null) {
                numValueOf = Integer.valueOf(viewLJJIJL.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
            Animator animator = feedMuteCoverBasePresenter.A;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = feedMuteCoverBasePresenter.B;
            if (animator2 != null) {
                animator2.cancel();
            }
            feedMuteCoverBasePresenter.getQuery().LJIIJ(R.id.rvr).LJJIJLIJ(0);
            final boolean z2 = true;
            feedMuteCoverBasePresenter.LJJJJ(true);
            feedMuteCoverBasePresenter.getQuery().LJIIJ(R.id.rvo).LIZJ(0.0f);
            feedMuteCoverBasePresenter.getQuery().LJIIJ(R.id.rvo).LJJIJLIJ(0);
            feedMuteCoverBasePresenter.getQuery().LJIIJ(R.id.rvp).LIZJ(0.0f);
            feedMuteCoverBasePresenter.getQuery().LJIIJ(R.id.rvp).LJJIJLIJ(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(feedMuteCoverBasePresenter.getQuery().LJIIJ(R.id.rvo).LJJIJIL(), "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(feedMuteCoverBasePresenter.getQuery().LJIIJ(R.id.rvp).LJJIJIL(), "alpha", 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            if (z) {
                j = 250;
            } else {
                j = 0;
            }
            animatorSet.setDuration(j);
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1CvU
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.v = 1;
                    if (z) {
                        this.a.LJJJJLI(z2);
                        MuteRemindManager.a.getClass();
                        MuteRemindManager.b = false;
                    }
                }
            });
            feedMuteCoverBasePresenter.getQuery().LJJ(new ALambdaS879S0100000_48(animatorSet, 362));
            MuteRemindManager.a.getClass();
            MuteRemindManager.c = System.currentTimeMillis();
        }
    }
}
