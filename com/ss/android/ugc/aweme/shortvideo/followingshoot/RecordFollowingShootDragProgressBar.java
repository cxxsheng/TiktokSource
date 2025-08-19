package com.ss.android.ugc.aweme.shortvideo.followingshoot;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class RecordFollowingShootDragProgressBar extends View {
    public Paint a;
    public RectF b;
    public RectF c;
    public float d;

    public final void setProgress(float f) {
        this.d = RangesKt___RangesKt.coerceAtLeast(0.0f, RangesKt___RangesKt.coerceAtMost(f, 1.0f));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.fol67.RecordFollowingShootDragProgressBar", "com_ss_android_ugc_aweme_shortvideo_followingshoot_RecordFollowingShootDragProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.d > 0.0f) {
            Paint paint = this.a;
            Paint paint2 = null;
            if (paint == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                paint = null;
            }
            paint.setColor(-1);
            RectF rectF = this.b;
            if (rectF == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rect");
                rectF = null;
            }
            float fWidth = rectF.width() * this.d;
            RectF rectF2 = this.c;
            if (rectF2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressRect");
                rectF2 = null;
            }
            RectF rectF3 = this.b;
            if (rectF3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rect");
                rectF3 = null;
            }
            rectF2.set(0.0f, 0.0f, fWidth, rectF3.height());
            RectF rectF4 = this.c;
            if (rectF4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressRect");
                rectF4 = null;
            }
            float f = 20;
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.0f;
            float fRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.0f;
            Paint paint3 = this.a;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
            } else {
                paint2 = paint3;
            }
            canvas.drawRoundRect(rectF4, fRoundToInt, fRoundToInt2, paint2);
        }
    }

    public RecordFollowingShootDragProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.a = paint;
        this.b = new RectF();
        this.c = new RectF();
        this.d = 0.0f;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.b;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rect");
            rectF = null;
        }
        rectF.set(0.0f, 0.0f, i, i2);
    }
}
