package com.ss.android.ugc.aweme.bizmodule.ugcfeed.widget.numindicator;

import X.C0XNL;
import X.C1383480lzr;
import X.C934720aK3;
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
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.widget.numindicator.NearbyUgcDetailNumIndicatorRecyclerView;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.widget.numindicator.NearbyUgcDetailNumIndicatorView;
import com.ss.android.ugc.aweme.detail.ui.DetailFeedOftenWatchIndicatorView;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class NearbyUgcDetailNumIndicatorView extends FrameLayout {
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

    public final TextView getMVideoNumText() {
        return (TextView) this.a.getValue();
    }

    public final NearbyUgcDetailNumIndicatorRecyclerView getRecyclerView() {
        return (NearbyUgcDetailNumIndicatorRecyclerView) this.k.getValue();
    }

    public final NearbyUgcDetailNumIndicatorLayoutManager getScaleLayoutManager() {
        return (NearbyUgcDetailNumIndicatorLayoutManager) this.j.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.ugcfeed.w.numindicator.NearbyUgcDetailNumIndicatorView", "com_ss_android_ugc_aweme_bizmodule_ugcfeed_widget_numindicator_NearbyUgcDetailNumIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyUgcDetailNumIndicatorView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26ec, this, true);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 76));
        this.c = (DetailFeedOftenWatchIndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sh3);
        this.d = UnitUtils.dp2px(18.0d) / UnitUtils.dp2px(101.0d);
        this.e = UnitUtils.dp2px(6.0d);
        this.g = -1;
        this.h = -1;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(389));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS547S0200000_22(context, this, 168));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 626));
    }

    public final void LIZJ(final int i, int i2) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int i3;
        if (i2 > 5) {
            View viewFindViewByPosition = getScaleLayoutManager().findViewByPosition(i);
            if (viewFindViewByPosition != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.gax);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View viewFindViewByPosition2 = getScaleLayoutManager().findViewByPosition(this.h);
            if (viewFindViewByPosition2 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition2, R.id.gax)) == null || (i3 = this.h) == i || i3 < 0) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                try {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ResourcesCompat.getDrawable(getContext().getResources(), R.drawable.__res_0x7f084a96, null));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.ugcfeed.w.numindicator.NearbyUgcDetailNumIndicatorView", "resetBackground", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(ResourcesCompat.getDrawable(getContext().getResources(), R.drawable.__res_0x7f084a97, null));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(6, 16);
            valueAnimatorOfInt.setDuration(250L);
            valueAnimatorOfInt.setInterpolator(new C1383480lzr());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 16));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0aK4
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (view != null) {
                        final NearbyUgcDetailNumIndicatorView nearbyUgcDetailNumIndicatorView = this;
                        final int i4 = i;
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0aK7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                nearbyUgcDetailNumIndicatorView.getRecyclerView().scrollToPosition(i4);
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
            ViewUtils.LJIILIIL(getRecyclerView(), 8);
            ViewUtils.LJIILIIL(getMVideoNumText(), 4);
        } else {
            ViewUtils.LJIILIIL(this, 0);
            ViewUtils.LJIILIIL(getRecyclerView(), 0);
            ViewUtils.LJIILIIL(this.c, 8);
            ViewUtils.LJIILIIL(getMVideoNumText(), 0);
        }
        LIZJ(i, i2);
        if (i2 == this.f && Math.abs(i - this.h) == 1) {
            if (i2 > 5) {
                getRecyclerView().smoothScrollToPosition(i);
                TimonTransmit.android_view_View_post(getRecyclerView(), new Runnable() { // from class: X.0aK8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getRecyclerView().smoothScrollToPosition(i);
                    }
                });
            } else {
                this.c.LIZ(i2, i);
            }
        } else {
            this.f = i2;
            if (i2 > 5) {
                C934720aK3 c934720aK3 = new C934720aK3();
                getRecyclerView().setAdapter(c934720aK3);
                c934720aK3.a.clear();
                int i5 = 0;
                do {
                    c934720aK3.a.add(0);
                    i5++;
                } while (i5 < i2);
                c934720aK3.notifyDataSetChanged();
                TimonTransmit.android_view_View_postDelayed(getRecyclerView(), new Runnable() { // from class: X.0aK5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NearbyUgcDetailNumIndicatorView nearbyUgcDetailNumIndicatorView = this.a;
                        nearbyUgcDetailNumIndicatorView.h = i;
                        nearbyUgcDetailNumIndicatorView.getRecyclerView().scrollToPosition(i);
                        NearbyUgcDetailNumIndicatorRecyclerView recyclerView = this.a.getRecyclerView();
                        final NearbyUgcDetailNumIndicatorView nearbyUgcDetailNumIndicatorView2 = this.a;
                        final int i6 = i;
                        final int i7 = i2;
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0aK6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                nearbyUgcDetailNumIndicatorView2.LIZJ(i6, i7);
                                nearbyUgcDetailNumIndicatorView2.getRecyclerView().scrollToPosition(i6);
                            }
                        });
                    }
                }, 0L);
            } else {
                this.c.LIZ(i2, i);
            }
        }
        TextView mVideoNumText = getMVideoNumText();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i + 1);
        sb.append('/');
        sb.append(i2);
        mVideoNumText.setText(StringBuilderCache.release(sb));
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = Observable.just("").delay(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 346), 131));
    }
}
