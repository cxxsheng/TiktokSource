package com.ss.android.ad.splash.core.ui.compliance.slide;

import X.C0X7D;
import X.C0XNL;
import X.C21364118cO;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SplashAdLeftSlideView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final LinearLayout c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;

    private final ArrowDrawable getArrowDrawable() {
        return (ArrowDrawable) this.d.getValue();
    }

    private final WaveDrawable getFirstWaveDrawable() {
        return (WaveDrawable) this.a.getValue();
    }

    private final WaveDrawable getSecondWaveDrawable() {
        return (WaveDrawable) this.b.getValue();
    }

    private final AnimatorSet getTitleAnimation() {
        return (AnimatorSet) this.e.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f) {
            this.f = true;
            getTitleAnimation().start();
            getFirstWaveDrawable().h = 160L;
            getSecondWaveDrawable().g = 160L;
            getFirstWaveDrawable().start();
            getSecondWaveDrawable().start();
            getArrowDrawable().start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f) {
            getTitleAnimation().cancel();
            getFirstWaveDrawable().stop();
            getSecondWaveDrawable().stop();
            getArrowDrawable().stop();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        getFirstWaveDrawable().draw(canvas);
        getSecondWaveDrawable().draw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.com6.sli9.SplashAdLeftSlideView", "com_ss_android_ad_splash_core_ui_compliance_slide_SplashAdLeftSlideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (!super.verifyDrawable(who) && !Intrinsics.areEqual(who, getFirstWaveDrawable()) && !Intrinsics.areEqual(who, getSecondWaveDrawable())) {
            return false;
        }
        return true;
    }

    public SplashAdLeftSlideView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(context, this, 27));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(context, this, 28));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(4);
        this.c = linearLayout;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 244));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(context, this, 29));
    }

    public final void LIZ(C21364118cO slideArea) {
        Intrinsics.checkNotNullParameter(slideArea, "slideArea");
        TextView textView = new TextView(getContext());
        textView.setText(slideArea.LIZ);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setEms(1);
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setShadowLayer(3.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
        this.c.addView(textView);
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(getArrowDrawable());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C0X7D.LIZLLL(15, imageView), C0X7D.LIZLLL(9, imageView));
        layoutParams.topMargin = C0X7D.LIZLLL(6, imageView);
        layoutParams.rightMargin = C0X7D.LIZLLL(3, imageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        this.c.addView(imageView);
        View view = this.c;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388629;
        addView(view, layoutParams2);
        setWillNotDraw(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE && mode != 0) {
            return;
        }
        float measuredHeight = getMeasuredHeight() * 0.12561576f;
        if (getMeasuredWidth() >= measuredHeight || size < measuredHeight) {
            return;
        }
        setMeasuredDimension((int) Math.ceil(measuredHeight), getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int iCeil = (int) Math.ceil(getHeight() * 0.12561576f);
        getFirstWaveDrawable().c = true;
        getSecondWaveDrawable().c = true;
        getFirstWaveDrawable().setBounds(0, 0, iCeil, getHeight());
        getSecondWaveDrawable().setBounds(0, 0, iCeil, getHeight());
    }
}
