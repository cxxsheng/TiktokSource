package com.ss.android.ugc.aweme.feed.skylight.container.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import defpackage.v2;

/* loaded from: classes12.dex */
public class SkylightLiveCircleView extends LiveCircleView {

    /* renamed from: m, reason: collision with root package name */
    public Paint f10081m;
    public Paint n;
    public int o;
    public int p;
    public int q;
    public float r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10082t;

    public void setDrawCircle(boolean z) {
        this.f10082t = z;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LiveCircleView
    public void setStrokeWidth(int i) {
        float f = i;
        this.f10081m.setStrokeWidth(f);
        this.n.setStrokeWidth(f);
        invalidate();
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LiveCircleView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawCircle(this.o, this.p, this.q, this.f10081m);
        if (this.f10082t) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.con.ui.SkylightLiveCircleView", "com_ss_android_ugc_aweme_feed_skylight_container_ui_SkylightLiveCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        this.f10081m.setAlpha((int) ((f + 0.5d) * 255.0d));
        this.n.setAlpha((int) (f * 255.0f));
        postInvalidate();
    }

    public SkylightLiveCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f10082t = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LiveCircleView
    public final void LIZJ(int i, int i2) {
        this.f10081m.setColor(i);
        this.n.setColor(i);
        this.f10081m.setShader(null);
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040364, R.attr.__res_0x7f04036d});
        int color = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"));
        int color2 = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"));
        typedArrayObtainStyledAttributes.recycle();
        this.f10081m = new Paint();
        this.f10081m.setShader(new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, color, color2, Shader.TileMode.MIRROR));
        this.f10081m.setAntiAlias(true);
        this.f10081m.setDither(true);
        this.f10081m.setStyle(Paint.Style.STROKE);
        this.f10081m.setStrokeWidth(UIUtils.dip2Px(context, 1.0f));
        this.n = new Paint(this.f10081m);
    }
}
