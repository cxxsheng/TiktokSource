package com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.rlv;

import X.C0XNL;
import X.C1362470lRy;
import X.C1362540lS5;
import X.InterfaceC1362520lS3;
import X.InterfaceC1362530lS4;
import X.InterpolatorC836940Wld;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MDLyricsSentenceItemView extends FrameLayout implements InterfaceC1362520lS3<C1362540lS5>, InterfaceC1362530lS4 {
    public C1362540lS5 a;
    public C1362470lRy b;
    public boolean c;
    public TextView d;
    public final float e;
    public float f;
    public final long g;
    public final InterpolatorC836940Wld h;
    public final Lazy i;
    public final Lazy j;

    public final C1362540lS5 getMViewInfo() {
        return this.a;
    }

    private final ValueAnimator getMZoomInAnimator() {
        return (ValueAnimator) this.i.getValue();
    }

    private final ValueAnimator getMZoomOutAnimator() {
        return (ValueAnimator) this.j.getValue();
    }

    public final void LIZ() {
        if (this.c) {
            return;
        }
        this.c = true;
        ValueAnimator mZoomInAnimator = getMZoomInAnimator();
        if (mZoomInAnimator != null) {
            mZoomInAnimator.cancel();
        }
        ValueAnimator mZoomOutAnimator = getMZoomOutAnimator();
        if (mZoomOutAnimator != null) {
            mZoomOutAnimator.cancel();
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(this.b.LJIIIIZZ);
        }
        ValueAnimator mZoomInAnimator2 = getMZoomInAnimator();
        if (mZoomInAnimator2 != null) {
            mZoomInAnimator2.start();
        }
    }

    public final void LIZIZ() {
        if (!this.c) {
            return;
        }
        this.c = false;
        ValueAnimator mZoomInAnimator = getMZoomInAnimator();
        if (mZoomInAnimator != null) {
            mZoomInAnimator.cancel();
        }
        ValueAnimator mZoomOutAnimator = getMZoomOutAnimator();
        if (mZoomOutAnimator != null) {
            mZoomOutAnimator.cancel();
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(this.b.LJII);
        }
        ValueAnimator mZoomOutAnimator2 = getMZoomOutAnimator();
        if (mZoomOutAnimator2 != null) {
            mZoomOutAnimator2.start();
        }
    }

    public final void setMViewInfo(C1362540lS5 c1362540lS5) {
        this.a = c1362540lS5;
    }

    public final void LIZJ(boolean z) {
        if (this.c) {
            return;
        }
        if (z) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setTextColor(this.b.LJIIIIZZ);
                return;
            }
            return;
        }
        TextView textView2 = this.d;
        if (textView2 == null) {
            return;
        }
        textView2.setTextColor(this.b.LJII);
    }

    @Override // X.InterfaceC1362530lS4
    public void setConfig(C1362470lRy config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
        this.f = config.LJIIIIZZ() / this.b.LJII();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.rlv.MDLyricsSentenceItemView", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_rlv_MDLyricsSentenceItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDLyricsSentenceItemView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C1362470lRy();
        this.e = 1.0f;
        this.f = 1.0f;
        this.g = 300L;
        this.h = new InterpolatorC836940Wld(0.25f, 0.1f, 0.25f, 1.0f);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 251));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 252));
        this.d = new TextView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(this.d, layoutParams);
    }

    @Override // X.InterfaceC1362520lS3
    public final void LJJJI(C1362540lS5 c1362540lS5) {
        C1362540lS5 info = c1362540lS5;
        Intrinsics.checkNotNullParameter(info, "info");
        this.a = info;
        TextView textView = this.d;
        if (textView != null) {
            textView.setGravity(17);
            textView.setTextColor(this.b.LJII);
            textView.setTextSize(this.b.LJII());
            textView.setMaxWidth(this.b.LJIIJ() - (this.b.LJFF() * 2));
            textView.setPadding(0, this.b.LJI(), 0, this.b.LJI());
            C1362470lRy c1362470lRy = this.b;
            textView.setShadowLayer(c1362470lRy.LJI, 0.0f, c1362470lRy.LJFF, c1362470lRy.LJ);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setText(info.LIZIZ.LIZ);
        }
        if (info.LIZLLL) {
            this.c = true;
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setScaleX(this.f);
                textView3.setScaleY(this.f);
                textView3.setTextColor(this.b.LJIIIIZZ);
                return;
            }
            return;
        }
        this.c = false;
        TextView textView4 = this.d;
        if (textView4 == null) {
            return;
        }
        textView4.setScaleX(this.e);
        textView4.setScaleY(this.e);
        textView4.setTextColor(this.b.LJII);
    }
}
