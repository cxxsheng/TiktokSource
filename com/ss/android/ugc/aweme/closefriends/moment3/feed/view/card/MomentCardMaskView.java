package com.ss.android.ugc.aweme.closefriends.moment3.feed.view.card;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentCardMaskView extends View {
    public final Paint a;
    public int b;
    public int c;
    public float d;
    public float e;

    public final int getBorderColor() {
        return this.c;
    }

    public final float getBorderWidth() {
        return this.d;
    }

    public final float getRadius() {
        return this.e;
    }

    public final int getSolidColorInt() {
        return this.b;
    }

    public final void setBorderColor(int i) {
        this.c = i;
    }

    public final void setBorderWidth(float f) {
        this.d = f;
    }

    public final void setRadius(float f) {
        this.e = f;
    }

    public final void setSolidColorInt(int i) {
        this.b = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.f.v.car.MomentCardMaskView", "com_ss_android_ugc_aweme_closefriends_moment3_feed_view_card_MomentCardMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.a.reset();
        this.a.setStyle(Paint.Style.FILL);
        this.a.setColor(this.b);
        RectF rectF = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        float f = this.e;
        canvas.drawRoundRect(rectF, f, f, this.a);
        this.a.reset();
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setColor(this.c);
        this.a.setStrokeWidth(this.d);
        RectF rectF2 = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        float f2 = 2;
        rectF2.inset(this.a.getStrokeWidth() / f2, this.a.getStrokeWidth() / f2);
        float f3 = this.e;
        canvas.drawRoundRect(rectF2, f3, f3, this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentCardMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Paint();
    }
}
