package com.ss.android.ugc.aweme.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SimpleVerticalTextView extends View {
    public String a;
    public final TextPaint b;
    public final float c;

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.a = text;
        requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.SimpleVerticalTextView", "com_ss_android_ugc_aweme_view_SimpleVerticalTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.a.length() == 0) {
            return;
        }
        float paddingStart = getPaddingStart();
        float paddingTop = getPaddingTop() - this.b.getFontMetrics().ascent;
        String str = this.a;
        for (int i = 0; i < str.length(); i++) {
            canvas.drawText(String.valueOf(str.charAt(i)), paddingStart, paddingTop, this.b);
            paddingTop += this.c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleVerticalTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "查看更多";
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060ad0));
        this.b = textPaint;
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        this.c = fontMetrics.descent - fontMetrics.ascent;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            java.lang.String r5 = r6.a
            int r1 = r5.length()
            r0 = 0
            r4 = 1
            if (r1 == 0) goto L35
            char r0 = r5.charAt(r0)
            android.text.TextPaint r1 = r6.b
            java.lang.String r0 = java.lang.String.valueOf(r0)
            float r3 = r1.measureText(r0)
            int r2 = kotlin.text.StringsKt.getLastIndex(r5)
            if (r4 > r2) goto L37
        L1e:
            char r0 = r5.charAt(r4)
            android.text.TextPaint r1 = r6.b
            java.lang.String r0 = java.lang.String.valueOf(r0)
            float r0 = r1.measureText(r0)
            float r3 = java.lang.Math.max(r3, r0)
            if (r4 == r2) goto L37
            int r4 = r4 + 1
            goto L1e
        L35:
            r1 = 0
            goto L41
        L37:
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            if (r0 == 0) goto L35
            float r1 = r0.floatValue()
        L41:
            float r2 = r6.c
            java.lang.String r0 = r6.a
            int r0 = r0.length()
            float r0 = (float) r0
            float r2 = r2 * r0
            int r0 = r6.getPaddingLeft()
            float r0 = (float) r0
            float r1 = r1 + r0
            int r0 = r6.getPaddingRight()
            float r0 = (float) r0
            float r1 = r1 + r0
            int r1 = (int) r1
            int r0 = r6.getPaddingTop()
            float r0 = (float) r0
            float r2 = r2 + r0
            int r0 = r6.getPaddingBottom()
            float r0 = (float) r0
            float r2 = r2 + r0
            int r0 = (int) r2
            r6.setMeasuredDimension(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.view.SimpleVerticalTextView.onMeasure(int, int):void");
    }
}
