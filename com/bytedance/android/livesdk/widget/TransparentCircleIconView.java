package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import X.C833970Wgq;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TransparentCircleIconView extends RoundCornerImageView {
    public final Paint b;
    public final Boolean c;
    public final float d;
    public final float e;
    public float f;
    public Function3<? super TransparentCircleIconView, ? super Canvas, ? super Paint, Unit> g;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setCircleRadius(float f) {
        this.f = f;
        requestLayout();
    }

    public final void setDrawAction(Function3<? super TransparentCircleIconView, ? super Canvas, ? super Paint, Unit> function3) {
        this.g = function3;
        requestLayout();
    }

    @Override // com.bytedance.android.livesdk.widget.roundcorner.RoundCornerImageView, com.bytedance.android.live.core.widget.HSImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.TransparentCircleIconView", "com_bytedance_android_livesdk_widget_TransparentCircleIconView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdk.widget.roundcorner.RoundCornerImageView, android.view.View
    public final void draw(Canvas canvas) {
        int iSaveLayer;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.c.booleanValue()) {
            iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        } else {
            iSaveLayer = 0;
        }
        super.draw(canvas);
        float f = this.f;
        if (f > 0.0f) {
            canvas.drawCircle(this.d, this.e, f, this.b);
        }
        Function3<? super TransparentCircleIconView, ? super Canvas, ? super Paint, Unit> function3 = this.g;
        if (function3 != null) {
            function3.invoke(this, canvas, this.b);
        }
        if (this.c.booleanValue()) {
            canvas.restoreToCount(iSaveLayer);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransparentCircleIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransparentCircleIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.b = paint;
        this.c = C833970Wgq.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04034f, R.attr.__res_0x7f040350, R.attr.__res_0x7f040353}, i, 0), "obtainStyledAttributes(...)");
        this.f = r1.getDimensionPixelSize(2, 0);
        this.d = r1.getDimensionPixelSize(0, 0);
        this.e = r1.getDimensionPixelSize(1, 0);
    }
}
