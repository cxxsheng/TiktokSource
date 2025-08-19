package com.ss.android.ugc.aweme.hotspot.ui.indicator;

import X.C0XNL;
import X.C1383480lzr;
import X.C934620aJt;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.detail.ui.DetailFeedOftenWatchIndicatorView;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotInnerBugfixAb;
import com.ss.android.ugc.aweme.hotspot.ui.indicator.HotSpotVideoNumIndicatorRecyclerView;
import com.ss.android.ugc.aweme.hotspot.ui.indicator.HotSpotVideoNumIndicatorView;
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
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class HotSpotVideoNumIndicatorView extends FrameLayout {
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
    public final Lazy k;

    private final boolean getNewVersion() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final HotSpotVideoNumIndicatorRecyclerView getMRecyclerView() {
        return (HotSpotVideoNumIndicatorRecyclerView) this.k.getValue();
    }

    public final HotSpotVideoNumIndicatorLayoutManager getMScaleLayoutManager() {
        return (HotSpotVideoNumIndicatorLayoutManager) this.j.getValue();
    }

    public final TextView getMVideoNumText() {
        return (TextView) this.a.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (HotspotInnerBugfixAb.LIZ()) {
            ViewParent parent = getMVideoNumText().getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            TransitionManager.endTransitions((ViewGroup) parent);
        }
    }

    public final void LJ() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = Observable.just("").delay(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 573), 220));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ui.ind1.HotSpotVideoNumIndicatorView", "com_ss_android_ugc_aweme_hotspot_ui_indicator_HotSpotVideoNumIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotVideoNumIndicatorView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d160f, this, true);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 325));
        this.c = (DetailFeedOftenWatchIndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sh3);
        this.d = UnitUtils.dp2px(18.0d) / UnitUtils.dp2px(101.0d);
        this.e = UnitUtils.dp2px(6.0d);
        this.g = -1;
        this.h = -1;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(663));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS547S0200000_22(context, this, 182));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 745));
    }

    public final void LIZIZ(final int i, final int i2) {
        if (i2 == this.f && Math.abs(i - this.h) == 1) {
            if (i2 > 5) {
                getMRecyclerView().smoothScrollToPosition(i);
                TimonTransmit.android_view_View_post(getMRecyclerView(), new Runnable() { // from class: X.0ZSp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getMRecyclerView().smoothScrollToPosition(i);
                    }
                });
                return;
            } else {
                this.c.LIZ(i2, i);
                return;
            }
        }
        this.f = i2;
        if (i2 > 5) {
            C934620aJt c934620aJt = new C934620aJt();
            getMRecyclerView().setAdapter(c934620aJt);
            c934620aJt.a.clear();
            int i3 = 0;
            do {
                c934620aJt.a.add(0);
                i3++;
            } while (i3 < i2);
            c934620aJt.notifyDataSetChanged();
            TimonTransmit.android_view_View_postDelayed(getMRecyclerView(), new Runnable() { // from class: X.0ZSo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HotSpotVideoNumIndicatorView hotSpotVideoNumIndicatorView = this.a;
                    hotSpotVideoNumIndicatorView.h = i;
                    hotSpotVideoNumIndicatorView.getMRecyclerView().scrollToPosition(i);
                    HotSpotVideoNumIndicatorRecyclerView mRecyclerView = this.a.getMRecyclerView();
                    final HotSpotVideoNumIndicatorView hotSpotVideoNumIndicatorView2 = this.a;
                    final int i4 = i;
                    final int i5 = i2;
                    TimonTransmit.android_view_View_post(mRecyclerView, new Runnable() { // from class: X.0ZSn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            hotSpotVideoNumIndicatorView2.LIZLLL(i4, i5);
                            hotSpotVideoNumIndicatorView2.getMRecyclerView().scrollToPosition(i4);
                        }
                    });
                }
            }, 0L);
            return;
        }
        this.c.LIZ(i2, i);
    }

    public final void LIZJ(int i, int i2) {
        int i3 = this.h;
        int i4 = this.g;
        if (i3 != i4 && i4 != i) {
            this.h = i4;
        }
        this.g = i;
        if (HotspotInnerBugfixAb.LIZ()) {
            if (i2 <= 1) {
                ViewUtils.LJIILIIL(this, 8);
                return;
            }
            if (i2 <= 5) {
                ViewUtils.LJIILIIL(this, 0);
                ViewUtils.LJIILIIL(this.c, 0);
                ViewUtils.LJIILIIL(getMRecyclerView(), 8);
                ViewUtils.LJIILIIL(getMVideoNumText(), 4);
                LIZLLL(i, i2);
                LIZIZ(i, i2);
                return;
            }
            LIZ();
            ViewUtils.LJIILIIL(this, 0);
            ViewUtils.LJIILIIL(getMRecyclerView(), 0);
            ViewUtils.LJIILIIL(this.c, 8);
            ViewUtils.LJIILIIL(getMVideoNumText(), 0);
            LIZLLL(i, i2);
            LIZIZ(i, i2);
            TextView mVideoNumText = getMVideoNumText();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i + 1);
            sb.append('/');
            sb.append(i2);
            mVideoNumText.setText(StringBuilderCache.release(sb));
            LJ();
            return;
        }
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
        TextView mVideoNumText2 = getMVideoNumText();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i + 1);
        sb2.append('/');
        sb2.append(i2);
        mVideoNumText2.setText(StringBuilderCache.release(sb2));
        LJ();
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
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f082561));
            }
            if (view != null) {
                view.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f082562));
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(6, 16);
            valueAnimatorOfInt.setDuration(250L);
            valueAnimatorOfInt.setInterpolator(new C1383480lzr());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, view, 28));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0ZRb
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (view2 != null) {
                        final HotSpotVideoNumIndicatorView hotSpotVideoNumIndicatorView = this;
                        final int i4 = i;
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0ZSm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                hotSpotVideoNumIndicatorView.getMRecyclerView().scrollToPosition(i4);
                            }
                        });
                    }
                }
            });
            valueAnimatorOfInt.start();
        }
    }
}
