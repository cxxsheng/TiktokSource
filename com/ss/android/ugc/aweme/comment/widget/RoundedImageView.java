package com.ss.android.ugc.aweme.comment.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RoundedImageView extends AppCompatImageView {
    public final Paint a;
    public final Path b;
    public final RectF c;
    public Integer d;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setBgColor(int i) {
        Paint paint = this.a;
        if (paint != null) {
            paint.setColor(i);
        }
        invalidate();
    }

    public final void setRadius(int i) {
        this.d = Integer.valueOf(i);
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.w.RoundedImageView", "com_ss_android_ugc_aweme_comment_widget_RoundedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Path path;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path2 = this.b;
        if (path2 != null) {
            path2.reset();
        }
        RectF rectF = this.c;
        if (rectF != null) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
        RectF rectF2 = this.c;
        if (rectF2 != null && (path = this.b) != null) {
            Integer num = this.d;
            Intrinsics.checkNotNull(num);
            float fIntValue = num.intValue();
            Intrinsics.checkNotNull(this.d);
            path.addRoundRect(rectF2, fIntValue, r0.intValue(), Path.Direction.CW);
        }
        Path path3 = this.b;
        if (path3 != null) {
            canvas.clipPath(path3);
        }
        RectF rectF3 = this.c;
        Intrinsics.checkNotNull(rectF3);
        Paint paint = this.a;
        Intrinsics.checkNotNull(paint);
        canvas.drawRect(rectF3, paint);
        super.onDraw(canvas);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.a = paint;
        this.b = new Path();
        this.c = new RectF();
        this.d = Integer.valueOf((int) UIUtils.dip2Px(context, 18.68f));
    }
}
