package com.ss.android.ugc.aweme.search.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RoundSmartImageView extends SmartImageView {
    public final Path a;
    public int b;
    public final RectF c;
    public Integer d;
    public final Paint e;

    public final Integer getBoarderColor() {
        return this.d;
    }

    public final int getRadius() {
        return this.b;
    }

    public final RectF getRect() {
        return this.c;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setBoarderColor(Integer num) {
        this.d = num;
    }

    public final void setRadius(int i) {
        this.b = i;
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ui.rou14", "com_ss_android_ugc_aweme_search_ui_RoundSmartImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.b > 0) {
            this.c.right = getMeasuredWidth();
            this.c.bottom = getMeasuredHeight();
            Path path = this.a;
            RectF rectF = this.c;
            int i = this.b;
            path.addRoundRect(rectF, i, i, Path.Direction.CW);
            canvas.clipPath(this.a);
            Integer num = this.d;
            if (num != null) {
                Paint paint = this.e;
                Intrinsics.checkNotNull(num);
                paint.setColor(num.intValue());
                this.e.setStyle(Paint.Style.STROKE);
                this.e.setStrokeWidth(1.0f);
                canvas.drawPath(this.a, this.e);
            }
        }
        try {
            super.draw(canvas);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ui.rou14", "dra", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundSmartImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Path();
        this.c = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.e = new Paint();
    }
}
