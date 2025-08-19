package com.ss.android.ugc.aweme.ml.video.annie;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RoundedFrameLayout extends FrameLayout {
    public float a;
    public final Path b;
    public final RectF c;

    public final void LIZ() {
        this.b.reset();
        float f = this.a;
        this.b.addRoundRect(this.c, new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
    }

    public final void setTopCornerRadius(float f) {
        this.a = f;
        LIZ();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path = this.b;
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            super.dispatchDraw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final void setTopCornerRadiusDp(float f) {
        this.a = TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
        LIZ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.ann.RoundedFrameLayout", "com_ss_android_ugc_aweme_ml_video_annie_RoundedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new Path();
        this.c = new RectF();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.radius, com.ss.android.ugc.aweme.R.attr.__res_0x7f04093b, com.ss.android.ugc.aweme.R.attr.roundBottomLeft, com.ss.android.ugc.aweme.R.attr.roundBottomRight, com.ss.android.ugc.aweme.R.attr.roundTopLeft, com.ss.android.ugc.aweme.R.attr.roundTopRight, com.ss.android.ugc.aweme.R.attr.roundedCornerRadius, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e08}, 0, 0);
            this.a = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c.set(0.0f, 0.0f, i, i2);
        LIZ();
    }
}
