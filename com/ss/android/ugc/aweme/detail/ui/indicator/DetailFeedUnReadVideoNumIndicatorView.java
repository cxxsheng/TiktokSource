package com.ss.android.ugc.aweme.detail.ui.indicator;

import X.C0XNL;
import X.C1032560crr;
import X.C1383480lzr;
import Y.AConsumerS133S0100000_46;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.transition.Fade;
import androidx.transition.Slide;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.detail.ui.DetailFeedOftenWatchIndicatorView;
import com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorRecyclerView;
import com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorView;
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
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class DetailFeedUnReadVideoNumIndicatorView extends FrameLayout {
    public final Lazy a;
    public Disposable b;
    public final DetailFeedOftenWatchIndicatorView c;
    public final float d;
    public final int e;
    public int f;
    public int g;
    public int h;
    public final Lazy i;
    public final Lazy j;

    public final int getMCurIndex() {
        return this.g;
    }

    public final int getMLastIndex() {
        return this.h;
    }

    public final DetailFeedOftenWatchIndicatorView getMOftenWatchIndicator() {
        return this.c;
    }

    public final DetailFeedUnReadVideoNumIndicatorRecyclerView getMRecyclerView() {
        return (DetailFeedUnReadVideoNumIndicatorRecyclerView) this.j.getValue();
    }

    public final DetailFeedUnReadVideoNumIndicatorLayoutManager getMScaleLayoutManager() {
        return (DetailFeedUnReadVideoNumIndicatorLayoutManager) this.i.getValue();
    }

    public final TextView getMVideoNumText() {
        return (TextView) this.a.getValue();
    }

    public final void LIZ() {
        ViewParent parent = getMVideoNumText().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new Fade(1));
        transitionSet.addTransition(new Fade(2));
        transitionSet.addTransition(new Slide(8388611));
        transitionSet.addTarget((View) getMVideoNumText());
        TransitionManager.beginDelayedTransition((ViewGroup) parent, transitionSet);
    }

    public final void setMCurIndex(int i) {
        this.g = i;
    }

    public final void setMLastIndex(int i) {
        this.h = i;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.ind1.DetailFeedUnReadVideoNumIndicatorView", "com_ss_android_ugc_aweme_detail_ui_indicator_DetailFeedUnReadVideoNumIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(final int i, final int i2) {
        if (i2 == this.f && Math.abs(i - this.h) == 1) {
            if (i2 > 5) {
                if (i >= 0 && i < i2) {
                    getMRecyclerView().smoothScrollToPosition(i);
                    TimonTransmit.android_view_View_post(getMRecyclerView(), new Runnable() { // from class: X.1APt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.getMRecyclerView().smoothScrollToPosition(i);
                        }
                    });
                    return;
                }
                return;
            }
            this.c.LIZ(i2, i);
            return;
        }
        this.f = i2;
        if (i2 > 5) {
            C1032560crr c1032560crr = new C1032560crr();
            getMRecyclerView().setAdapter(c1032560crr);
            c1032560crr.a.clear();
            int i3 = 0;
            do {
                c1032560crr.a.add(0);
                i3++;
            } while (i3 < i2);
            c1032560crr.notifyDataSetChanged();
            TimonTransmit.android_view_View_postDelayed(getMRecyclerView(), new Runnable() { // from class: X.1APp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setMLastIndex(i);
                    this.a.getMRecyclerView().scrollToPosition(i);
                    DetailFeedUnReadVideoNumIndicatorRecyclerView mRecyclerView = this.a.getMRecyclerView();
                    final DetailFeedUnReadVideoNumIndicatorView detailFeedUnReadVideoNumIndicatorView = this.a;
                    final int i4 = i;
                    final int i5 = i2;
                    TimonTransmit.android_view_View_post(mRecyclerView, new Runnable() { // from class: X.1APr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            detailFeedUnReadVideoNumIndicatorView.LIZLLL(i4, i5);
                            detailFeedUnReadVideoNumIndicatorView.getMRecyclerView().scrollToPosition(i4);
                        }
                    });
                }
            }, 0L);
            return;
        }
        this.c.LIZ(i2, i);
    }

    public void LIZJ(int i, int i2) {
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
        LIZLLL(i, i2);
        LIZIZ(i, i2);
        getMVideoNumText().setText(getContext().getString(R.string.__res_0x7f11244c, Integer.valueOf(i + 1), Integer.valueOf(i2)));
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = Observable.just("").delay(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 181), 32));
    }

    public final void LIZLLL(final int i, int i2) {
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
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f08178f));
            }
            if (view != null) {
                view.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f081790));
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(6, 16);
            valueAnimatorOfInt.setDuration(250L);
            valueAnimatorOfInt.setInterpolator(new C1383480lzr());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, view, 24));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.1APq
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (view2 != null) {
                        final DetailFeedUnReadVideoNumIndicatorView detailFeedUnReadVideoNumIndicatorView = this;
                        final int i4 = i;
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.1APs
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                detailFeedUnReadVideoNumIndicatorView.getMRecyclerView().scrollToPosition(i4);
                            }
                        });
                    }
                }
            });
            valueAnimatorOfInt.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailFeedUnReadVideoNumIndicatorView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d09d6, this, true);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS538S0200000_13(this, context, 12));
        this.c = (DetailFeedOftenWatchIndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sh3);
        this.d = UnitUtils.dp2px(18.0d) / UnitUtils.dp2px(101.0d);
        this.e = UnitUtils.dp2px(6.0d);
        this.g = -1;
        this.h = -1;
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS571S0200000_46(context, this, 33));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 332));
    }
}
