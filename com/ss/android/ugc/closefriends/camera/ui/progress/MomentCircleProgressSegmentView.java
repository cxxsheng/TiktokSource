package com.ss.android.ugc.closefriends.camera.ui.progress;

import X.C0XNL;
import X.C1392670mEg;
import X.InterpolatorC1392680mEh;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class MomentCircleProgressSegmentView extends C1392670mEg {

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13790t;
    public final Lazy u;
    public boolean v;
    public final InterpolatorC1392680mEh w;
    public final int x;

    public void LJ(float f, int i) {
        throw null;
    }

    private final RectF getMArcRectF() {
        return (RectF) this.u.getValue();
    }

    private final boolean getOpenEnterEditPageOptimize() {
        return ((Boolean) this.f13790t.getValue()).booleanValue();
    }

    @Override // X.C1392670mEg
    public final void LIZJ() {
        this.c.setStrokeCap(Paint.Cap.BUTT);
        Intrinsics.checkNotNullExpressionValue(null, "recordData");
        throw null;
    }

    @Override // X.C1392670mEg, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.r != 2) {
            LIZLLL(canvas, Math.min((this.b / this.n) * 360, 360.0f));
            if (this.v) {
                LIZIZ(canvas);
                return;
            }
            return;
        }
        LIZJ();
        throw null;
    }

    @Override // X.C1392670mEg, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.ui.progress.MomentCircleProgressSegmentView", "com_ss_android_ugc_closefriends_camera_ui_progress_MomentCircleProgressSegmentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1392670mEg
    public void LIZIZ(Canvas canvas) {
        if (this.a != null) {
            Paint paint = this.f;
            long jCalculateRealTime = 0;
            int interpolation = 255;
            if (!this.v) {
                long jUptimeMillis = SystemClock.uptimeMillis() - 0;
                int i = this.x;
                if (jUptimeMillis > i) {
                    this.v = true;
                } else {
                    interpolation = (int) (255 * this.w.getInterpolation(jUptimeMillis / i));
                }
            }
            paint.setAlpha(interpolation);
            int size = this.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                TimeSpeedModelExtension timeSpeedModelExtension = this.a.get(i2);
                jCalculateRealTime += TimeSpeedModelExtension.calculateRealTime(timeSpeedModelExtension.getDuration(), timeSpeedModelExtension.getSpeed());
                float fMin = Math.min((jCalculateRealTime / this.n) * 360, 360.0f);
                if (fMin < 360.0f) {
                    if (canvas != null) {
                        canvas.drawArc(getMArcRectF(), fMin - 90.0f, 4.0f, false, this.f);
                    }
                } else if (canvas != null) {
                    canvas.drawArc(getMArcRectF(), (fMin - 90.0f) - 2.0f, 4.0f, false, this.f);
                }
            }
        }
    }

    public void LIZLLL(Canvas canvas, float f) {
        if (canvas != null) {
            canvas.drawArc(getMArcRectF(), -90.0f, f, false, this.d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentCircleProgressSegmentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13790t = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(739));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1174));
        float fDip2Px = UIUtils.dip2Px(context, 6.0f);
        this.v = true;
        this.w = new InterpolatorC1392680mEh();
        this.x = 400;
        Paint paint = this.d;
        if (paint != null) {
            paint.setStrokeWidth(fDip2Px);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
        }
        Paint paint2 = this.f;
        if (paint2 != null) {
            paint2.setStrokeWidth(fDip2Px);
            paint2.setStyle(Paint.Style.STROKE);
        }
        Paint paint3 = this.c;
        if (paint3 != null) {
            paint3.setStrokeWidth(fDip2Px);
            paint3.setStyle(Paint.Style.STROKE);
        }
        Paint paint4 = this.e;
        if (paint4 != null) {
            paint4.setStrokeWidth(fDip2Px);
            paint4.setStyle(Paint.Style.STROKE);
        }
        Paint paint5 = this.g;
        if (paint5 != null) {
            paint5.setStrokeWidth(fDip2Px);
            paint5.setStyle(Paint.Style.STROKE);
        }
        Paint paint6 = this.h;
        if (paint6 != null) {
            paint6.setStrokeWidth(fDip2Px);
            paint6.setStyle(Paint.Style.STROKE);
        }
    }
}
