package com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator;

import X.C0XNL;
import X.C1383480lzr;
import X.C939540aRp;
import Y.AConsumerS109S0100000_22;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.transition.Fade;
import android.transition.Slide;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator.TeenHotSpotVideoNumIndicatorRecyclerView;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator.TeenHotSpotVideoNumIndicatorView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class TeenHotSpotVideoNumIndicatorView extends FrameLayout {
    public final Lazy a;
    public Disposable b;
    public final TeenDetailFeedOftenWatchIndicatorView c;
    public final float d;
    public final int e;
    public int f;
    public int g;
    public int h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    private final boolean getNewVersion() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final TeenHotSpotVideoNumIndicatorRecyclerView getMRecyclerView() {
        return (TeenHotSpotVideoNumIndicatorRecyclerView) this.k.getValue();
    }

    public final TeenHotSpotVideoNumIndicatorLayoutManager getMScaleLayoutManager() {
        return (TeenHotSpotVideoNumIndicatorLayoutManager) this.j.getValue();
    }

    public final TextView getMVideoNumText() {
        return (TextView) this.a.getValue();
    }

    public final void LIZ() {
        if (!getNewVersion()) {
            return;
        }
        ViewParent parent = getMVideoNumText().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new Fade(1));
        transitionSet.addTransition(new Fade(2));
        transitionSet.addTransition(new Slide(8388611)).addTarget((View) getMVideoNumText());
        TransitionManager.beginDelayedTransition((ViewGroup) parent, transitionSet);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.det2.ui.ind1.TeenHotSpotVideoNumIndicatorView", "com_ss_android_ugc_aweme_teen_detailfeed_ui_indicator_TeenHotSpotVideoNumIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenHotSpotVideoNumIndicatorView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3650, this, true);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 780));
        this.c = (TeenDetailFeedOftenWatchIndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sh3);
        this.d = UnitUtils.dp2px(18.0d) / UnitUtils.dp2px(101.0d);
        this.e = UnitUtils.dp2px(6.0d);
        this.g = -1;
        this.h = -1;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(959));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS547S0200000_22(context, this, 196));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 779));
    }

    public final void LIZJ(final int i, int i2) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int i3;
        if (i2 > 5) {
            View viewFindViewByPosition = getMScaleLayoutManager().findViewByPosition(i);
            View view = null;
            if (viewFindViewByPosition != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.gax);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View viewFindViewByPosition2 = getMScaleLayoutManager().findViewByPosition(this.h);
            if (viewFindViewByPosition2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition2, R.id.gax)) != null && (i3 = this.h) != i && i3 >= 0) {
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f085db2));
            }
            if (view != null) {
                view.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f085db3));
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(6, 16);
            valueAnimatorOfInt.setDuration(250L);
            valueAnimatorOfInt.setInterpolator(new C1383480lzr());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, view, 40));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0aRq
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (view2 != null) {
                        final TeenHotSpotVideoNumIndicatorView teenHotSpotVideoNumIndicatorView = this;
                        final int i4 = i;
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0aRt
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                teenHotSpotVideoNumIndicatorView.getMRecyclerView().scrollToPosition(i4);
                            }
                        });
                    }
                }
            });
            valueAnimatorOfInt.start();
        }
    }

    public final void LIZIZ(final int i, final int i2) {
        int i3 = this.h;
        int i4 = this.g;
        if (i3 != i4 && i4 != i) {
            this.h = i4;
        }
        this.g = i;
        LIZ();
        if (i2 <= 1) {
            ViewUtils.LJIILIIL(this, 8);
            return;
        }
        if (i2 <= 5) {
            ViewUtils.LJIILIIL(this, 0);
            ViewUtils.LJIILIIL(this.c, 0);
            ViewUtils.LJIILIIL(getMRecyclerView(), 8);
            ViewUtils.LJIILIIL(getMVideoNumText(), 4);
        } else {
            ViewUtils.LJIILIIL(this, 0);
            ViewUtils.LJIILIIL(getMRecyclerView(), 0);
            ViewUtils.LJIILIIL(this.c, 8);
            ViewUtils.LJIILIIL(getMVideoNumText(), 0);
        }
        LIZJ(i, i2);
        if (i2 == this.f && Math.abs(i - this.h) == 1) {
            if (i2 > 5) {
                getMRecyclerView().smoothScrollToPosition(i);
                TimonTransmit.android_view_View_post(getMRecyclerView(), new Runnable() { // from class: X.0aRu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getMRecyclerView().smoothScrollToPosition(i);
                    }
                });
            } else {
                this.c.LIZ(i2, i);
            }
        } else {
            this.f = i2;
            if (i2 > 5) {
                C939540aRp c939540aRp = new C939540aRp();
                getMRecyclerView().setAdapter(c939540aRp);
                c939540aRp.a.clear();
                int i5 = 0;
                do {
                    c939540aRp.a.add(0);
                    i5++;
                } while (i5 < i2);
                c939540aRp.notifyDataSetChanged();
                TimonTransmit.android_view_View_postDelayed(getMRecyclerView(), new Runnable() { // from class: X.0aRr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TeenHotSpotVideoNumIndicatorView teenHotSpotVideoNumIndicatorView = this.a;
                        teenHotSpotVideoNumIndicatorView.h = i;
                        teenHotSpotVideoNumIndicatorView.getMRecyclerView().scrollToPosition(i);
                        TeenHotSpotVideoNumIndicatorRecyclerView mRecyclerView = this.a.getMRecyclerView();
                        final TeenHotSpotVideoNumIndicatorView teenHotSpotVideoNumIndicatorView2 = this.a;
                        final int i6 = i;
                        final int i7 = i2;
                        TimonTransmit.android_view_View_post(mRecyclerView, new Runnable() { // from class: X.0aRs
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                teenHotSpotVideoNumIndicatorView2.LIZJ(i6, i7);
                                teenHotSpotVideoNumIndicatorView2.getMRecyclerView().scrollToPosition(i6);
                            }
                        });
                    }
                }, 0L);
            } else {
                this.c.LIZ(i2, i);
            }
        }
        getMVideoNumText().setText(getContext().getString(R.string.__res_0x7f118895, Integer.valueOf(i + 1), Integer.valueOf(i2)));
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = Observable.just("").delay(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 676), 247));
    }
}
