package com.bytedance.ies.ugc.aweme.classroom.course.video.base;

import X.AbstractC843410Ww4;
import X.C1383550lzy;
import X.C842130Wu0;
import X.C842180Wu5;
import X.C844080Wx9;
import X.C844740WyD;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.dux.interpolator.EaseOutInterpolator;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.PlayerLayerVisibilityDispatcherVM;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public abstract class BaseFullScreenPanelPresenter extends AbstractC843410Ww4 implements InterfaceC2362161HRz {

    /* renamed from: m, reason: collision with root package name */
    public boolean f7605m;
    public final ViewModelLazy n = new ViewModelLazy(Reflection.getOrCreateKotlinClass(PlayerLayerVisibilityDispatcherVM.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), 0);
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 72));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 71));

    public abstract int C0();

    public abstract void y0();

    public abstract int z0();

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C842180Wu5.LJIILL(this, this);
    }

    public final PlayerLayerVisibilityDispatcherVM x0() {
        return (PlayerLayerVisibilityDispatcherVM) this.n.getValue();
    }

    public ViewGroup.LayoutParams D0() {
        return new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 354, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public FrameLayout.LayoutParams B0() {
        float f;
        DisplayMetrics displayMetrics;
        if (PadUtils.LIZJ()) {
            f = 375;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 238;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        return new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics)), -1);
    }

    public final void w0() {
        int i;
        String str;
        int height;
        if (C842130Wu0.LIZJ(QPresenterKt.getContext(this))) {
            i = R.id.n75;
        } else {
            i = R.id.rkm;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        if (C842130Wu0.LIZJ(QPresenterKt.getContext(this))) {
            str = "translationX";
        } else {
            str = "translationY";
        }
        if (C842130Wu0.LIZJ(QPresenterKt.getContext(this))) {
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
        } else {
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, str, 0.0f, height);
        objectAnimatorOfFloat.setInterpolator(new EaseOutInterpolator());
        objectAnimatorOfFloat.setDuration(250L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Wtt
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C842130Wu0.LJ(this.a.getView());
            }
        });
        objectAnimatorOfFloat.start();
    }

    public final void showWithAnimation() {
        int i;
        String str;
        int height;
        float fFloatValue;
        float f;
        DisplayMetrics displayMetrics;
        if (C842130Wu0.LIZJ(QPresenterKt.getContext(this))) {
            i = R.id.n75;
        } else {
            i = R.id.rkm;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        if (C842130Wu0.LIZJ(QPresenterKt.getContext(this))) {
            str = "translationX";
        } else {
            str = "translationY";
        }
        if (C842130Wu0.LIZJ(QPresenterKt.getContext(this))) {
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
        } else {
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        }
        Float fValueOf = Float.valueOf(height);
        if (fValueOf.floatValue() == 0.0f) {
            if (C842130Wu0.LIZJ(QPresenterKt.getContext(this))) {
                if (PadUtils.LIZJ()) {
                    f = 375;
                    displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                } else {
                    f = 238;
                    displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                }
                fFloatValue = TypedValue.applyDimension(1, f, displayMetrics);
            } else {
                Integer num = 354;
                fFloatValue = TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
        } else {
            fFloatValue = fValueOf.floatValue();
        }
        C844080Wx9.LIZ("FullScreenPanelAnimator", "start " + fFloatValue + " view.translation : [" + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTranslationX() + ", " + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTranslationY() + ']');
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, str, fFloatValue, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new C1383550lzy());
        objectAnimatorOfFloat.setDuration(250L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Wtu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                C842130Wu0.LJFF(this.a.getView());
            }
        });
        objectAnimatorOfFloat.start();
    }

    @Override // X.AbstractC843410Ww4
    public void s0(QModel qModel) {
        C842130Wu0.LJ(getView());
        C842180Wu5.LJIILJJIL(this, this);
    }

    public final void v0(boolean z) {
        C842130Wu0.LJ(getView());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n83);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ucz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        if (z) {
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view).addView((View) this.p.getValue(), new ViewGroup.LayoutParams(-1, -1));
            View view2 = (View) this.p.getValue();
            Intrinsics.checkNotNullExpressionValue(view2, "<get-landscapeLayout>(...)");
            C842130Wu0.LJFF(view2);
        } else {
            View view3 = getView();
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view3).addView((View) this.o.getValue(), new ViewGroup.LayoutParams(-1, -1));
            View view4 = (View) this.o.getValue();
            Intrinsics.checkNotNullExpressionValue(view4, "<get-portraitLayout>(...)");
            C842130Wu0.LJFF(view4);
        }
        y0();
        this.f7605m = true;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C842130Wu0.LJ(getView());
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 interfaceC842820Wv7, String str, FirstFrameEvent firstFrameEvent) {
        C844740WyD.LIZIZ(interfaceC842820Wv7, firstFrameEvent);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
        if (z && !z2) {
            v0(C842130Wu0.LIZLLL(Integer.valueOf(i)));
            C842130Wu0.LJ(getView());
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (z) {
            v0(C842130Wu0.LIZJ(QPresenterKt.getContext(this)));
        } else {
            C842130Wu0.LJ(getView());
        }
    }
}
