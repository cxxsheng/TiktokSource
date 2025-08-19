package com.bytedance.android.ui.ec.widget.guide;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.guide.ECFunctionGuideView;
import com.bytedance.android.ui.ec.widget.tools.UnitExtensionKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ECGuideBubbleView extends FrameLayout implements ECFunctionGuideView.FunctionLayer {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public TextView g;
    public final Path h;
    public final Paint i;
    public final FrameLayout.LayoutParams j;

    @Override // com.bytedance.android.ui.ec.widget.guide.ECFunctionGuideView.FunctionLayer
    public View getView() {
        return this;
    }

    @Override // com.bytedance.android.ui.ec.widget.guide.ECFunctionGuideView.FunctionLayer
    public FrameLayout.LayoutParams getLayerParams() {
        return this.j;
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
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.gu.ECGuideBubbleView", "com_bytedance_android_ui_ec_widget_guide_ECGuideBubbleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = getMeasuredWidth() - this.e;
        this.h.moveTo(measuredWidth, this.a);
        this.h.lineTo(measuredWidth - this.b, this.a);
        int i = this.c;
        this.h.lineTo((measuredWidth - (this.b / 2.0f)) - i, i);
        Path path = this.h;
        int i2 = this.b;
        float f = measuredWidth - (i2 / 2.0f);
        float f2 = measuredWidth - (i2 / 2.0f);
        int i3 = this.c;
        path.quadTo(f, 0.0f, f2 + i3, i3);
        this.h.close();
        canvas.drawPath(this.h, this.i);
    }

    public ECGuideBubbleView(Context context) {
        super(context);
        this.h = new Path();
        Paint paint = new Paint();
        this.i = paint;
        this.j = new FrameLayout.LayoutParams(-2, -2);
        setWillNotDraw(false);
        this.c = UnitExtensionKt.dp2px(1);
        this.a = UnitExtensionKt.dp2px(5);
        this.b = UnitExtensionKt.dp2px(10);
        this.e = UnitExtensionKt.dp2px(11);
        this.d = UnitExtensionKt.dp2px(44);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.g = new TextView(context);
        paint.setColor(-654311424);
        this.g.setBackgroundResource(R.drawable.__res_0x7f0818a1);
        this.g.setTextColor(-1);
        this.f = UnitExtensionKt.dp2px(6);
        this.g.setGravity(17);
        this.g.setTextSize(1, 14.0f);
        int iDp2px = UnitExtensionKt.dp2px(12);
        this.g.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
    }

    public void setSingleData(int i, int i2, String str, String str2) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, this.d);
        layoutParams.topMargin = this.a;
        addView(this.g, layoutParams);
        this.g.setText(str);
        this.g.setIncludeFontPadding(false);
        this.g.measure(0, 0);
        int measuredWidth = (this.g.getMeasuredWidth() - (this.b / 2)) - this.e;
        FrameLayout.LayoutParams layoutParams2 = this.j;
        layoutParams2.leftMargin = i - measuredWidth;
        layoutParams2.topMargin = i2 + this.f;
    }

    public void setMulData(Context context, int i, int i2, int i3, Function1<TextView, Unit> function1) {
        if (context != null) {
            int iDp2px = UnitExtensionKt.dp2px(16);
            int iDp2px2 = UnitExtensionKt.dp2px(12);
            this.g.setPadding(iDp2px, iDp2px2, iDp2px, iDp2px2);
            this.g.setGravity(3);
            this.g.setLineSpacing(UnitExtensionKt.dp2px(5), 1.0f);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, -2);
        layoutParams.topMargin = this.a;
        addView(this.g, layoutParams);
        if (function1 != null) {
            function1.invoke(this.g);
        }
        int i4 = (i3 - (this.b / 2)) - this.e;
        FrameLayout.LayoutParams layoutParams2 = this.j;
        layoutParams2.leftMargin = i - i4;
        layoutParams2.topMargin = i2 + this.f;
    }
}
