package com.bytedance.android.livesdk.widget.gesture;

import X.C0XNL;
import X.InterfaceC1729406jB;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public abstract class IndicatorView extends LinearLayout implements InterfaceC1729406jB {
    public float a;
    public float b;
    public float c;
    public ImageView d;
    public ProgressBar e;
    public Disposable f;
    public final ViewPropertyAnimator g;
    public int h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IndicatorView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d3845;
    }

    public abstract int[] getIconArray();

    public abstract float getMaxValue();

    public abstract float getMinValue();

    public abstract float getSystemValue();

    public abstract void setValue(float f);

    public final float getCurrentValue() {
        return this.a;
    }

    public final float getPercent() {
        return this.c;
    }

    public final float getStepValue() {
        return this.b;
    }

    @Override // X.InterfaceC1729406jB
    public final void LJ() {
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1729406jB
    public final void hide() {
        setAlpha(0.0f);
        setVisibility(4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJ();
        this.g.cancel();
    }

    @Override // X.InterfaceC1729406jB
    public final void LIZ() {
        LJIIIZ();
        float maxValue = this.a + this.b;
        if (maxValue > getMaxValue()) {
            maxValue = getMaxValue();
        }
        LJIIIIZZ(maxValue);
    }

    @Override // X.InterfaceC1729406jB
    public final void LIZIZ() {
        LJIIIZ();
        float minValue = this.a - this.b;
        if (minValue < getMinValue()) {
            minValue = getMinValue();
        }
        LJIIIIZZ(minValue);
    }

    @Override // X.InterfaceC1729406jB
    public final void LIZLLL() {
        this.f = Observable.timer(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 967), 628), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(551), 628));
    }

    public void LJIIIZ() {
        if (!isShown()) {
            setVisibility(0);
            this.g.setDuration(200L).alpha(1).setListener(null).start();
        }
        LJ();
        this.a = getSystemValue();
        LJIIJ(getSystemValue());
        LJIIJJI(getSystemValue());
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lqm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    public final void setCurrentValue(float f) {
        this.a = f;
    }

    public final void setPercent(float f) {
        this.c = f;
    }

    public final void setStepValue(float f) {
        this.b = f;
    }

    public boolean LJIIIIZZ(float f) {
        if (f == this.a) {
            return false;
        }
        setValue(f);
        this.a = f;
        return true;
    }

    public final void LJIIJJI(float f) {
        this.c = (100 * f) / getMaxValue();
        ProgressBar progressBar = this.e;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBar = null;
        }
        TimonTransmit.android_view_View_post(progressBar, new Runnable() { // from class: X.06ja
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ProgressBar progressBar2 = null;
                if (Build.VERSION.SDK_INT >= 24) {
                    ProgressBar progressBar3 = this.a.e;
                    if (progressBar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                        progressBar3 = null;
                    }
                    progressBar3.setProgress((int) this.a.getPercent(), true);
                } else {
                    ProgressBar progressBar4 = this.a.e;
                    if (progressBar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                        progressBar4 = null;
                    }
                    progressBar4.setProgress((int) this.a.getPercent());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateProgressBar, progress=");
                ProgressBar progressBar5 = this.a.e;
                if (progressBar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    progressBar2 = progressBar5;
                }
                sb.append(progressBar2.getProgress());
                Logger.d("IndicatorView", StringBuilderCache.release(sb));
            }
        });
    }

    public final void setStepCount(int i) {
        float maxValue = getMaxValue() / i;
        this.b = maxValue;
        if (0.0f == maxValue) {
            this.b = 0.1f;
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.ges.IndicatorView", "com_bytedance_android_livesdk_widget_gesture_IndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJ(float f) {
        int length = 0;
        if (getIconArray().length == 0) {
            return;
        }
        ImageView imageView = null;
        if (getIconArray().length == 1) {
            ImageView imageView2 = this.d;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("icon");
            } else {
                imageView = imageView2;
            }
            imageView.setImageResource(getIconArray()[0]);
            return;
        }
        float maxValue = (getMaxValue() - getMinValue()) / (getIconArray().length - 1);
        if (f > getMinValue()) {
            length = 1;
        }
        if (f > maxValue) {
            while (f > maxValue) {
                f -= maxValue;
                length++;
            }
        }
        if (length >= getIconArray().length && this.h != getIconArray().length - 1) {
            length = getIconArray().length - 1;
        }
        if (this.h != length && length < getIconArray().length) {
            this.h = length;
            ImageView imageView3 = this.d;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("icon");
            } else {
                imageView = imageView3;
            }
            imageView.setImageResource(getIconArray()[length]);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IndicatorView(Context ctx, AttributeSet attributeSet, int i, int i2) {
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        i = (i2 & 4) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        super(ctx, attributeSet, i);
        this.a = -1.0f;
        View.inflate(ctx, getLayoutId(), this);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "animate(...)");
        this.g = viewPropertyAnimatorAnimate;
        float maxValue = getMaxValue() / 10;
        this.b = maxValue;
        if (0.0f == maxValue) {
            this.b = 0.1f;
        }
        this.h = -1;
    }
}
