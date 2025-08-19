package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C0XNL;
import X.InterpolatorC729390ScY;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.vesdk.VERecordData;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class CircleProgressSegmentView extends ProgressSegmentView {
    public final float F;
    public final float G;
    public final int H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final float f12640J;
    public boolean K;
    public final InterpolatorC729390ScY L;
    public final int M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public float f12641O;
    public float P;
    public float Q;

    private final RectF getMArcRectF() {
        return (RectF) this.I.getValue();
    }

    public final int LJII() {
        if (this.K) {
            return this.H;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - 0;
        int i = this.M;
        if (jUptimeMillis > i) {
            this.K = true;
            return this.H;
        }
        return (int) (this.H * this.L.getInterpolation(jUptimeMillis / i));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.x == 2) {
            LIZJ(canvas);
            return;
        }
        canvas.drawArc(getMArcRectF(), -90.0f, Math.min((this.c / this.q) * 360, 360.0f), false, this.e);
        if (this.K) {
            LIZIZ(canvas);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.CircleProgressSegmentView", "com_ss_android_ugc_aweme_shortvideo_widget_CircleProgressSegmentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView
    public final void LIZIZ(Canvas canvas) {
        if (this.a != null) {
            this.g.setAlpha(LJII());
            int size = this.a.size();
            long jCalculateRealTime = 0;
            for (int i = 0; i < size; i++) {
                TimeSpeedModelExtension timeSpeedModelExtension = this.a.get(i);
                jCalculateRealTime += TimeSpeedModelExtension.calculateRealTime(timeSpeedModelExtension.getDuration(), timeSpeedModelExtension.getSpeed());
                float fMin = Math.min((jCalculateRealTime / this.q) * 360, 360.0f);
                if (fMin < 360.0f) {
                    if (canvas != null) {
                        canvas.drawArc(getMArcRectF(), fMin - 90.0f, this.F, false, this.g);
                    }
                } else if (canvas != null) {
                    canvas.drawArc(getMArcRectF(), (fMin - 90.0f) - this.G, this.F, false, this.g);
                }
            }
        }
    }

    public final void LJIIIIZZ(float f) {
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f2 = this.f12640J;
        float f3 = (measuredWidth - f) + f2;
        float f4 = (measuredHeight - f) + f2;
        float f5 = (measuredWidth + f) - f2;
        float f6 = (measuredHeight + f) - f2;
        if (f3 == this.N && f4 == this.f12641O && f5 == this.P && f6 == this.Q) {
            return;
        }
        getMArcRectF().left = f3;
        getMArcRectF().top = f4;
        getMArcRectF().right = f5;
        getMArcRectF().bottom = f6;
        this.N = f3;
        this.f12641O = f4;
        this.P = f5;
        this.Q = f6;
        invalidate();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView
    public final void LIZJ(Canvas canvas) {
        int i;
        this.d.setStrokeCap(Paint.Cap.BUTT);
        List<VERecordData.VERecordSegmentData> recordData = this.y;
        Intrinsics.checkNotNullExpressionValue(recordData, "recordData");
        Iterator it = ((ArrayList) recordData).iterator();
        long j = 0;
        long j2 = 0;
        while (it.hasNext()) {
            j2 += ((VERecordData.VERecordSegmentData) it.next()).mVideoLength;
        }
        float f = 360.0f / j2;
        Iterator it2 = ((ArrayList) this.y).iterator();
        int i2 = 0;
        float f2 = -90.0f;
        int i3 = 0;
        float f3 = -90.0f;
        while (it2.hasNext()) {
            int i4 = i3 + 1;
            float f4 = ((VERecordData.VERecordSegmentData) it2.next()).mVideoLength * f;
            if (i3 == this.z) {
                if (this.D != null && this.C >= j) {
                    float f5 = f * 1000;
                    this.e.setStrokeCap(Paint.Cap.BUTT);
                    float fMin = Math.min(this.C * f5, f4);
                    if (canvas != null) {
                        i = 255;
                        canvas.drawArc(getMArcRectF(), f3, fMin, false, this.e);
                    } else {
                        i = 255;
                    }
                    List<TimeSpeedModelExtension> list = this.D;
                    if (list != null) {
                        float fCalculateRealTime = f3;
                        for (TimeSpeedModelExtension timeSpeedModelExtension : list) {
                            fCalculateRealTime += TimeSpeedModelExtension.calculateRealTime(timeSpeedModelExtension.getDuration(), timeSpeedModelExtension.getSpeed()) * f5;
                            if (fCalculateRealTime < f4 + f3 && canvas != null) {
                                canvas.drawArc(getMArcRectF(), fCalculateRealTime - this.G, this.F, false, this.g);
                            }
                        }
                    }
                } else {
                    i = 255;
                }
                if (this.w) {
                    this.k.setAlpha((int) (this.v * i));
                    if (canvas != null) {
                        f3 = f3;
                        canvas.drawArc(getMArcRectF(), f3, f4, false, this.k);
                    }
                }
            } else if (canvas != null) {
                f3 = f3;
                canvas.drawArc(getMArcRectF(), f3, f4, false, this.f);
            }
            f3 += f4;
            i3 = i4;
            j = 0;
        }
        if (this.K) {
            List<VERecordData.VERecordSegmentData> recordData2 = this.y;
            Intrinsics.checkNotNullExpressionValue(recordData2, "recordData");
            Iterator it3 = ((ArrayList) recordData2).iterator();
            long j3 = 0;
            while (it3.hasNext()) {
                j3 += ((VERecordData.VERecordSegmentData) it3.next()).mVideoLength;
            }
            float f6 = 360.0f / j3;
            this.g.setAlpha(LJII());
            Iterator it4 = ((ArrayList) this.y).iterator();
            while (it4.hasNext()) {
                int i5 = i2 + 1;
                float f7 = ((VERecordData.VERecordSegmentData) it4.next()).mVideoLength * f6;
                if (i2 == this.z) {
                    this.j.setAlpha((int) (this.u * 255));
                    if (canvas != null) {
                        canvas.drawArc(getMArcRectF(), f2 - this.G, this.F, false, this.j);
                    }
                } else if (canvas != null) {
                    canvas.drawArc(getMArcRectF(), f2 - this.G, this.F, false, this.g);
                }
                f2 += f7;
                i2 = i5;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleProgressSegmentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleProgressSegmentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.F = 4.6f;
        float f = 2;
        this.G = 4.6f / f;
        this.H = 255;
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 651));
        float fDip2Px = UIUtils.dip2Px(context, 6.0f);
        this.f12640J = fDip2Px / f;
        this.K = true;
        this.L = new InterpolatorC729390ScY(4.0f);
        this.M = 400;
        Paint paint = this.e;
        if (paint != null) {
            paint.setStrokeWidth(fDip2Px);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
        }
        Paint paint2 = this.g;
        if (paint2 != null) {
            paint2.setStrokeWidth(fDip2Px);
            paint2.setStyle(Paint.Style.STROKE);
        }
        Paint paint3 = this.d;
        if (paint3 != null) {
            paint3.setStrokeWidth(fDip2Px);
            paint3.setStyle(Paint.Style.STROKE);
        }
        Paint paint4 = this.f;
        if (paint4 != null) {
            paint4.setStrokeWidth(fDip2Px);
            paint4.setStyle(Paint.Style.STROKE);
        }
        Paint paint5 = this.j;
        if (paint5 != null) {
            paint5.setStrokeWidth(fDip2Px);
            paint5.setStyle(Paint.Style.STROKE);
        }
        Paint paint6 = this.k;
        if (paint6 != null) {
            paint6.setStrokeWidth(fDip2Px);
            paint6.setStyle(Paint.Style.STROKE);
        }
        this.N = -1.0f;
        this.f12641O = -1.0f;
        this.P = -1.0f;
        this.Q = -1.0f;
    }
}
