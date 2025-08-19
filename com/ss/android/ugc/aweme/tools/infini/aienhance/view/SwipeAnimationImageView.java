package com.ss.android.ugc.aweme.tools.infini.aienhance.view;

import X.C0XNL;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class SwipeAnimationImageView extends ImageView {
    public final int a;
    public final int b;
    public Function0<Unit> c;
    public ValueAnimator d;
    public final Path e;
    public final Paint f;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setActionEndListener(Function0<Unit> function0) {
        this.c = function0;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aie3.v.SwipeAnimationImageView", "com_ss_android_ugc_aweme_tools_infini_aienhance_view_SwipeAnimationImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        float animatedFraction;
        float animatedFraction2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.e.reset();
            float width = getWidth();
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                animatedFraction2 = valueAnimator2.getAnimatedFraction();
            } else {
                animatedFraction2 = 0.0f;
            }
            float f = width * animatedFraction2;
            this.e.moveTo(f, 0.0f);
            this.e.lineTo(getWidth(), 0.0f);
            this.e.lineTo(getWidth(), getHeight());
            this.e.lineTo(f, getHeight());
            this.e.close();
            canvas.clipPath(this.e);
        }
        super.onDraw(canvas);
        ValueAnimator valueAnimator3 = this.d;
        if (valueAnimator3 != null && valueAnimator3.isRunning()) {
            float width2 = getWidth();
            ValueAnimator valueAnimator4 = this.d;
            if (valueAnimator4 != null) {
                animatedFraction = valueAnimator4.getAnimatedFraction();
            } else {
                animatedFraction = 0.0f;
            }
            float f2 = width2 * animatedFraction;
            canvas.drawRect(f2, RangesKt___RangesKt.coerceAtLeast((this.b - this.a) / 2, 0.0f), f2 + 2, RangesKt___RangesKt.coerceAtMost(r2 - ((r2 - this.a) / 2), this.b), this.f);
        }
    }

    public SwipeAnimationImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ResUtil.INSTANCE.getClass();
        int iLIZ = ResUtil.LIZ(520.0f);
        this.a = iLIZ;
        int screenHeight = UIUtils.getScreenHeight(getContext());
        this.b = screenHeight;
        this.e = new Path();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(2.0f);
        paint.setShader(new LinearGradient(0.0f, RangesKt___RangesKt.coerceAtLeast((screenHeight - iLIZ) / 2, 0.0f), 0.0f, RangesKt___RangesKt.coerceAtMost(screenHeight - r2, screenHeight), new int[]{0, Color.argb(204, 255, 255, 255), 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f = paint;
    }
}
