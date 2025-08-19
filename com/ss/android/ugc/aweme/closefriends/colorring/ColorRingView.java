package com.ss.android.ugc.aweme.closefriends.colorring;

import X.C0XNL;
import X.C1877270yqI;
import X.C1877290yqK;
import X.InterfaceC1853210yDU;
import android.animation.Animator;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ColorRingView extends FrameLayout implements InterfaceC1853210yDU {
    public final Lazy a;
    public final Lazy b;
    public LottieAnimationView c;
    public C1877290yqK d;
    public boolean e;

    @Override // X.InterfaceC1853210yDU
    public C1877290yqK getUIState() {
        return this.d;
    }

    private final ViewStub getLottieViewStub() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewStub) value;
    }

    public final ColorCircleView getColorCircle() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ColorCircleView) value;
    }

    public final boolean LIZIZ() {
        if (this.d.LIZ() && getVisibility() == 0) {
            if (getColorCircle().getVisibility() == 0 || this.e) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZJ() {
        if (this.d.LIZ()) {
            ViewExtensionsKt.LJIIIIZZ(this);
            ColorCircleView colorCircle = getColorCircle();
            C1877290yqK uiData = this.d;
            colorCircle.getClass();
            Intrinsics.checkNotNullParameter(uiData, "uiData");
            if (uiData.LIZ()) {
                colorCircle.b = uiData.LIZLLL;
                colorCircle.c = uiData.LJ;
                ViewExtensionsKt.LJIIIIZZ(colorCircle);
                Paint paint = colorCircle.a;
                paint.setStrokeWidth(uiData.LIZJ);
                C1877270yqI c1877270yqI = uiData.LJI;
                if (c1877270yqI != null) {
                    paint.setShader(new LinearGradient(0.0f, 0.0f, colorCircle.getWidth(), 0.0f, c1877270yqI.LIZ, c1877270yqI.LIZIZ, Shader.TileMode.REPEAT));
                } else {
                    paint.setColor(uiData.LIZIZ);
                }
                colorCircle.invalidate();
            } else {
                ViewExtensionsKt.makeGone(colorCircle);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show circle color uiState = ");
            sb.append(this.d);
            ALog.i("MomentColorRingView", StringBuilderCache.release(sb));
            return;
        }
        ViewExtensionsKt.makeGone(this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.col58.ColorRingView", "com_ss_android_ugc_aweme_closefriends_colorring_ColorRingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorRingView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2617, this, true);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 286));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 287));
        this.d = new C1877290yqK(false, 0, 0.0f, 0.0f, 0.0f, null, null, 120);
    }

    @Override // X.InterfaceC1853210yDU
    public final void LIZ(C1877290yqK uiData, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        if (Intrinsics.areEqual(this.d, uiData)) {
            return;
        }
        this.d = uiData;
        if (this.e) {
            return;
        }
        String str = uiData.LJFF;
        if (str == null) {
            LIZJ();
            return;
        }
        if (this.c == null && getLottieViewStub().getParent() != null) {
            this.c = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getLottieViewStub().inflate(), R.id.n_4_res_0x7f0a5f4b);
        }
        final LottieAnimationView lottieAnimationView = this.c;
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.setAnimation(str);
        lottieAnimationView.removeAllAnimatorListeners();
        lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0yqL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZJ();
                this.a.e = false;
                lottieAnimationView.setImageDrawable(null);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZJ();
                this.a.e = false;
                lottieAnimationView.setImageDrawable(null);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ColorRingView colorRingView = this.a;
                colorRingView.e = true;
                ViewExtensionsKt.makeGone(colorRingView.getColorCircle());
                ViewExtensionsKt.LJIIIIZZ(lottieAnimationView);
            }
        });
        ALog.i("MomentColorRingView", "start to play lottie animation");
        lottieAnimationView.playAnimation();
    }
}
