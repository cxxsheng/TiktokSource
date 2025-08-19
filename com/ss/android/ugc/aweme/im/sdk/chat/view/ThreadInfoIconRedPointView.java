package com.ss.android.ugc.aweme.im.sdk.chat.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ThreadInfoIconRedPointView extends AppCompatImageView {
    public final Path a;
    public final Path b;
    public boolean c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final Paint h;

    public final Paint getRedPointPaint() {
        return this.h;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setNeedRedPoint(boolean z) {
        this.c = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.ThreadInfoIconRedPointView", "com_ss_android_ugc_aweme_im_sdk_chat_view_ThreadInfoIconRedPointView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.c) {
            canvas.drawCircle((getWidth() / 2) + this.e, (getHeight() / 2) + this.f, this.d, this.h);
            this.a.reset();
            this.b.reset();
            this.a.addRect(0.0f, 0.0f, getWidth(), getHeight(), Path.Direction.CW);
            this.b.addCircle((getWidth() / 2) + this.e, (getHeight() / 2) + this.f, this.g, Path.Direction.CW);
            this.a.op(this.b, Path.Op.DIFFERENCE);
            canvas.clipPath(this.a);
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadInfoIconRedPointView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadInfoIconRedPointView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Path();
        this.b = new Path();
        this.d = UExKt.dp(3);
        this.e = UExKt.dp(10) - UExKt.dp(3);
        this.f = -(UExKt.dp(10) - UExKt.dp(3));
        this.g = UExKt.dp(5);
        Paint paint = new Paint(1);
        this.h = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
    }
}
