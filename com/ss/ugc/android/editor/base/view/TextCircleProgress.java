package com.ss.ugc.android.editor.base.view;

import X.C0SW2;
import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TextCircleProgress extends View {
    public final Paint a;
    public final Paint b;
    public final int c;
    public final int d;
    public final float e;
    public int f;
    public String g;
    public final int h;
    public final RectF i;

    public final int getMaxProgress() {
        return this.h;
    }

    public final void setProgressTextSize(float f) {
        this.b.setTextSize(f);
    }

    public final void setProgress(int i) {
        this.f = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('%');
        this.g = StringBuilderCache.release(sb);
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.v.TextCircleProgress", "com_ss_ugc_android_editor_base_view_TextCircleProgress_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.i;
        float f = this.e;
        float f2 = 2;
        rectF.set(f / f2, f / f2, getWidth() - (this.e / f2), getHeight() - (this.e / f2));
        this.a.setColor(this.c);
        canvas.drawArc(this.i, -90.0f, (this.f / this.h) * 360, false, this.a);
        this.a.setColor(this.d);
        canvas.drawArc(this.i, -90.0f, 360.0f, false, this.a);
        canvas.drawText(this.g, getWidth() / 2.0f, (getHeight() / 2) + (Math.abs(this.b.ascent() + this.b.descent()) / f2), this.b);
    }

    public TextCircleProgress(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06163d);
        this.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06163c);
        float fLIZ = C0SW2.LIZ(2.0f);
        this.e = fLIZ;
        this.f = 40;
        this.g = "100%";
        this.h = 100;
        this.i = new RectF();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(fLIZ);
        paint2.setAntiAlias(true);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setTextSize(C0SW2.LIZ(11.0f));
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
    }
}
