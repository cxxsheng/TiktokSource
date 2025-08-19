package com.ss.android.ugc.aweme.search.vision.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class RoundedImageView extends AppCompatImageView {
    public final Path a;
    public boolean b;
    public float c;
    public float d;
    public boolean e;

    public final boolean getUseCanvasWidth() {
        return this.e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setUseCanvasWidth(boolean z) {
        this.e = z;
    }

    public final void setRadius(float f) {
        this.b = false;
        this.c = f;
        invalidate();
    }

    public final void setRadiusFraction(float f) {
        this.b = true;
        this.d = f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.RoundedImageView", "com_ss_android_ugc_aweme_search_vision_widget_RoundedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.b) {
            float f = this.d;
            if (this.e) {
                width = canvas.getWidth();
            } else {
                width = getWidth();
            }
            this.c = f * width;
        }
        if (this.c > 0.0f) {
            this.a.reset();
            Path path = this.a;
            float width2 = getWidth();
            float height = getHeight();
            float f2 = this.c;
            path.addRoundRect(0.0f, 0.0f, width2, height, f2, f2, Path.Direction.CW);
            canvas.clipPath(this.a);
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Path();
    }
}
