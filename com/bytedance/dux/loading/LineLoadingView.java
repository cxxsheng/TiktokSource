package com.bytedance.dux.loading;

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

/* loaded from: classes12.dex */
public class LineLoadingView extends View {
    public int a;
    public final RectF b;
    public final RectF c;
    public final int d;
    public final Paint e;
    public final Paint f;

    public final int getBarHeight() {
        return this.d;
    }

    public final Paint getBgPaint() {
        return this.f;
    }

    public final RectF getBoundsRect() {
        return this.b;
    }

    public final Paint getIndicatorPaint() {
        return this.e;
    }

    public final RectF getIndicatorRect() {
        return this.c;
    }

    public final int getProgress() {
        return this.a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawRect(this.b, this.f);
        canvas.drawRect(this.c, this.e);
    }

    public final void setProgress(int i) {
        this.a = i;
        this.c.right = this.b.right * (i / 100.0f);
        invalidate();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.loa5.LineLoadingView", "com_bytedance_dux_loading_LineLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMinimumHeight(this.d);
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LineLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new RectF();
        this.c = new RectF();
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Paint paint = new Paint();
        paint.setColor(-1333211);
        this.e = paint;
        Paint paint2 = new Paint();
        paint2.setColor(872415231);
        this.f = paint2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        RectF rectF = this.b;
        int i5 = this.d;
        float f = (i2 - i5) / 2.0f;
        rectF.top = f;
        float f2 = (i2 + i5) / 2.0f;
        rectF.bottom = f2;
        float f3 = i;
        rectF.right = f3;
        RectF rectF2 = this.c;
        rectF2.top = f;
        rectF2.bottom = f2;
        rectF2.right = f3 * (this.a / 100.0f);
    }
}
