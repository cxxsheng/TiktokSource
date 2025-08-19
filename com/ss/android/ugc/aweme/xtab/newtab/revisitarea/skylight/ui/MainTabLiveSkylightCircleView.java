package com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import defpackage.v2;

/* loaded from: classes12.dex */
public class MainTabLiveSkylightCircleView extends LiveCircleView {

    /* renamed from: m, reason: collision with root package name */
    public Paint f13751m;
    public Paint n;
    public int o;
    public int p;
    public int q;
    public float r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13752t;

    public void setDrawCircle(boolean z) {
        this.f13752t = z;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LiveCircleView
    public void setStrokeWidth(int i) {
        float f = i;
        this.f13751m.setStrokeWidth(f);
        this.n.setStrokeWidth(f);
        invalidate();
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LiveCircleView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawCircle(this.o, this.p, this.q, this.f13751m);
        if (this.f13752t) {
            canvas.drawCircle(this.o, this.p, this.r, this.n);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LiveCircleView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.revisitarea.sky.ui.MainTabLiveSkylightCircleView", "com_ss_android_ugc_aweme_xtab_newtab_revisitarea_skylight_ui_MainTabLiveSkylightCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LiveCircleView
    public void setFraction(float f) {
        this.r = this.q + (this.s * f);
        if (f >= 0.5d) {
            f = Math.abs(f - 1.0f);
        }
        this.f13751m.setAlpha((int) ((f + 0.5d) * 255.0d));
        this.n.setAlpha((int) (f * 255.0f));
        postInvalidate();
    }

    public MainTabLiveSkylightCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f13752t = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LiveCircleView
    public final void LIZJ(int i, int i2) {
        this.f13751m.setColor(i);
        this.n.setColor(i);
        this.f13751m.setShader(null);
        this.n.setShader(null);
        invalidate();
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LiveCircleView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.o = getMeasuredWidth() / 2;
        this.p = getMeasuredHeight() / 2;
        int measuredHeight = (getMeasuredHeight() / 2) - getPaddingBottom();
        this.q = measuredHeight;
        this.r = measuredHeight;
        this.s = getPaddingBottom();
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LiveCircleView
    public final void LIZ(Context context, AttributeSet attributeSet) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764");
        this.f13751m = new Paint();
        this.f13751m.setShader(new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, Shader.TileMode.MIRROR));
        this.f13751m.setAntiAlias(true);
        this.f13751m.setDither(true);
        this.f13751m.setStyle(Paint.Style.STROKE);
        this.f13751m.setStrokeWidth(UIUtils.dip2Px(context, 1.0f));
        this.n = new Paint(this.f13751m);
    }
}
