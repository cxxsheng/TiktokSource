package com.ss.android.ad.splash.core.ui.button.wave;

import X.C0X7D;
import X.C0XNL;
import X.C18ZB;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.anim.WaveDrawable;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SplashAdCommonWaveButtonView extends FrameLayout implements C18ZB {
    public final View a;
    public boolean b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public boolean g;
    public Rect h;
    public boolean i;

    @Override // X.C18ZB
    public View getAnchorView() {
        return this.a;
    }

    private final WaveDrawable getFirstWaveDrawable() {
        return (WaveDrawable) this.d.getValue();
    }

    private final WaveDrawable getSecondWaveDrawable() {
        return (WaveDrawable) this.e.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.b && this.i && this.f) {
            getFirstWaveDrawable().stop();
            getSecondWaveDrawable().stop();
        }
    }

    public final void LIZIZ() {
        if (this.b && this.i && this.f) {
            getFirstWaveDrawable().stop();
            getSecondWaveDrawable().stop();
        }
        this.c = true;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b && this.f && !this.i) {
            this.i = true;
            getFirstWaveDrawable().i = 200L;
            getSecondWaveDrawable().i = 1000 + 200;
            getFirstWaveDrawable().start();
            getSecondWaveDrawable().start();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.b && !this.c) {
            if (this.g && this.f) {
                this.g = false;
                setWaveRange(getFirstWaveDrawable());
                setWaveRange(getSecondWaveDrawable());
            }
            if (this.f) {
                getFirstWaveDrawable().draw(canvas);
                getSecondWaveDrawable().draw(canvas);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.but.wave.SplashAdCommonWaveButtonView", "com_ss_android_ad_splash_core_ui_button_wave_SplashAdCommonWaveButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    private final void setWaveRange(WaveDrawable waveDrawable) {
        View view = this.a;
        Rect rect = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        Rect rect2 = new Rect(rect);
        rect2.left -= C0X7D.LIZLLL(this.h.left, this);
        rect2.top -= C0X7D.LIZLLL(this.h.top, this);
        rect2.right += C0X7D.LIZLLL(this.h.right, this);
        rect2.bottom += C0X7D.LIZLLL(this.h.bottom, this);
        waveDrawable.LIZIZ(new RectF(rect), new RectF(rect2));
    }

    public SplashAdCommonWaveButtonView(Context context, View adButton) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adButton, "adButton");
        new LinkedHashMap();
        super(context);
        this.a = adButton;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 237));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 238));
        this.g = true;
        this.h = new Rect();
        setClipChildren(false);
        addView(adButton);
    }

    public final void LIZ(Rect rect, float f) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.b = true;
        setWillNotDraw(false);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3FFFFFF");
        getFirstWaveDrawable().LIZ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        getSecondWaveDrawable().LIZ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        getFirstWaveDrawable().d = f;
        getSecondWaveDrawable().d = f;
        this.f = true;
        this.h = rect;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g = true;
    }
}
