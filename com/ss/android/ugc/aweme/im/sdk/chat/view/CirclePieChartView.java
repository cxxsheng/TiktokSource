package com.ss.android.ugc.aweme.im.sdk.chat.view;

import X.C0XNL;
import X.C1865790yXm;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class CirclePieChartView extends View {
    public float a;
    public final RectF b;
    public int c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    private final int getColorDayMode() {
        return ((Number) this.e.getValue()).intValue();
    }

    private final int getColorNightMode() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final Paint getPaint() {
        return (Paint) this.f.getValue();
    }

    public final int getCircleColor() {
        if (C1865790yXm.LJIILJJIL()) {
            return getColorNightMode();
        }
        return getColorDayMode();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.CirclePieChartView", "com_ss_android_ugc_aweme_im_sdk_chat_view_CirclePieChartView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.c >= 0) {
            getPaint().setColor(this.c);
        } else if (C1865790yXm.LJIILJJIL()) {
            getPaint().setColor(getColorNightMode());
        } else {
            getPaint().setColor(getColorDayMode());
        }
        getPaint().setStyle(Paint.Style.FILL);
        float f = 4;
        float width = getWidth() / f;
        float height = getHeight() / f;
        float height2 = getHeight() - height;
        RectF rectF = this.b;
        rectF.left = width;
        rectF.top = height;
        rectF.right = getWidth() - width;
        rectF.bottom = height2;
        canvas.drawArc(rectF, 270.0f, this.a * 360.0f, true, getPaint());
        getPaint().setStrokeWidth(3.0f);
        float f2 = height2 - height;
        float f3 = 2;
        getPaint().setStyle(Paint.Style.STROKE);
        canvas.drawCircle(getWidth() / f3, getHeight() / f3, (f2 / f3) + (f2 / 5), getPaint());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CirclePieChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.c = -1;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 338));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 337));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(589));
    }
}
