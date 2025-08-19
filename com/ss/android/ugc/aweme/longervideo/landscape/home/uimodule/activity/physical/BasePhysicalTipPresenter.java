package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.physical;

import X.C2302608tR;
import X.C23527093q;
import X.C23529093s;
import X.InterpolatorC699100RNp;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Build;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public abstract class BasePhysicalTipPresenter extends LandscapeActivityBasePresenter {
    public Job g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 427));
    public final AnimatorSet i;
    public final C23527093q j;
    public boolean k;

    public abstract LottieAnimationView d0();

    public abstract boolean e0();

    public abstract ProgressBar f0();

    public final C23529093s b0() {
        return (C23529093s) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.g = null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.093q] */
    public BasePhysicalTipPresenter() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new InterpolatorC699100RNp(0.42f, 0.0f, 0.58f, 1.0f));
        animatorSet.setDuration(200L);
        this.i = animatorSet;
        this.j = new AnimatorListenerAdapter() { // from class: X.093q
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                this.a.getQuery().gone();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.getQuery().gone();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public void Z() {
        ProgressBar progressBarF0 = f0();
        LottieAnimationView lottieAnimationViewD0 = d0();
        float f = 36;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) progressBarF0, 192));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) progressBarF0, 193));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS208S0200000_1(progressBarF0, lottieAnimationViewD0, 32));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationViewD0, 194));
        this.i.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat4, valueAnimatorOfFloat3);
    }

    public final void i0() {
        String str;
        MutableLiveData<Boolean> mutableLiveData;
        if (!getQuery().isVisible()) {
            C23529093s c23529093sB0 = b0();
            if (c23529093sB0 != null && (mutableLiveData = c23529093sB0.f1310t) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            this.i.cancel();
            getQuery().visible();
            TimonTransmit.android_animation_Animator_removeListener(this.i, this.j);
            this.k = false;
            this.i.start();
            Aweme currentAweme = V().getCurrentAweme();
            if (currentAweme == null) {
                return;
            }
            boolean zE0 = e0();
            String str2 = V().g1;
            boolean zUl1 = V().ul1(currentAweme.getAid());
            if (zE0) {
                str = "change_volume_show";
            } else {
                str = "change_brightness_show";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("author_id", currentAweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("group_id", currentAweme.getAid());
            eventMapBuilderNewBuilder.appendParam("is_landscape_status", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("is_landscape_first", zUl1 ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logLandscapePhysicalShow", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
        }
    }

    public final void c0(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        if (getQuery().isVisible()) {
            this.i.cancel();
            ((C2302608tR) this.e.getValue()).b = z;
            if (Build.VERSION.SDK_INT >= 26) {
                if (!this.k) {
                    this.k = true;
                    TimonTransmit.android_animation_Animator_addListener(this.i, this.j);
                }
                C23529093s c23529093sB0 = b0();
                if (c23529093sB0 != null && (mutableLiveData2 = c23529093sB0.f1310t) != null) {
                    mutableLiveData2.setValue(Boolean.FALSE);
                }
                this.i.reverse();
                return;
            }
            C23529093s c23529093sB02 = b0();
            if (c23529093sB02 != null && (mutableLiveData = c23529093sB02.f1310t) != null) {
                mutableLiveData.setValue(Boolean.FALSE);
            }
            getQuery().gone();
        }
    }

    public final void k0(long j, boolean z) {
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.g = null;
        if (j <= 0) {
            c0(z);
        } else {
            this.g = BuildersKt__Builders_commonKt.launch$default(QPresenterKt.LIZ(this), null, null, new BasePhysicalTipPresenter$startHideJob$1(j, this, z, null), 3, null);
        }
    }
}
