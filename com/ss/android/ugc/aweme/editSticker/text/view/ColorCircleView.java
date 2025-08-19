package com.ss.android.ugc.aweme.editSticker.text.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;

/* loaded from: classes14.dex */
public class ColorCircleView extends View {
    public Paint a;
    public Paint b;
    public final int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Drawable j;

    public int getColor() {
        return this.f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.ColorCircleView", "com_ss_android_ugc_aweme_editSticker_text_view_ColorCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth() / 2;
        if (this.h) {
            if (!this.g) {
                this.b.setAlpha(76);
                this.b.setStrokeWidth(this.e);
                if (this.j != null) {
                    float f = width;
                    canvas.drawCircle(f, f, width - (this.e * 2), this.a);
                } else if (!this.i) {
                    this.b.setColor(this.a.getColor());
                    float f2 = width;
                    canvas.drawCircle(f2, f2, (width - (this.e * 2)) - (this.d * 2), this.b);
                    canvas.drawCircle(f2, f2, (width - (this.e * 2)) - (this.d * 2), this.a);
                } else {
                    this.b.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4CFFFFFF"));
                    float f3 = width;
                    canvas.drawCircle(f3, f3, width - this.d, this.a);
                    canvas.drawCircle(f3, f3, width - (this.d * 2), this.b);
                }
            } else {
                this.b.setAlpha(255);
                this.b.setStrokeWidth(this.e);
                this.b.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                if (this.i) {
                    float f4 = width;
                    canvas.drawCircle(f4, f4, width - this.d, this.b);
                    canvas.drawCircle(f4, f4, (width - this.e) - (this.d * 2), this.a);
                } else {
                    float f5 = width;
                    canvas.drawCircle(f5, f5, width - (this.d * 2), this.b);
                    canvas.drawCircle(f5, f5, (width - (this.e * 2)) - (this.d * 2), this.a);
                }
            }
            if (this.j != null) {
                int iDip2Px = (int) UIUtils.dip2Px(16.0f);
                int width2 = (getWidth() - iDip2Px) / 2;
                int height = (getHeight() - iDip2Px) / 2;
                this.j.setBounds(width2, height, width2 + iDip2Px, iDip2Px + height);
                this.j.draw(canvas);
                return;
            }
            return;
        }
        float f6 = width;
        canvas.drawCircle(f6, f6, (width - this.c) - 4, this.b);
        canvas.drawCircle(f6, f6, width - (this.c * 2), this.a);
    }

    public ColorCircleView(Context context, boolean z) {
        this(context, (AttributeSet) null);
        this.h = z;
        this.j = getResources().getDrawable(R.drawable.__res_0x7f08344a);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i), View.getDefaultSize(getSuggestedMinimumHeight(), i2));
    }

    public ColorCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 6;
        this.d = 6;
        this.e = 6;
        this.f = -1;
        this.d = (int) UIUtils.dip2Px(1.0f);
        this.e = (int) UIUtils.dip2Px(2.0f);
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
        this.b.setAntiAlias(true);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setStrokeWidth(6);
        Paint paint2 = new Paint();
        this.a = paint2;
        paint2.setColor(this.f);
        this.a.setAntiAlias(true);
        this.a.setStyle(Paint.Style.FILL);
        this.a.setStrokeWidth(6);
    }
}
