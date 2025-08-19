package com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TeenCloseButton extends View {
    public final Paint a;
    public final Paint b;

    public final void setButtonColor(int i) {
        this.a.setColor(i);
        this.b.setColor(i);
        invalidate();
    }

    public final void setCrossLineSize(float f) {
        this.a.setStrokeWidth(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.pho54.TeenCloseButton", "com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenCloseButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.a.getStrokeWidth() <= 0.0f) {
            this.a.setStrokeWidth(UIUtils.dip2Px(getContext(), 2.0f));
        }
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float fMin = Math.min((getHeight() - getPaddingTop()) - getPaddingBottom(), (getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.20833333f;
        float paddingLeft = getPaddingLeft() + fMin + ((r7 - r3) / 2.0f) + (this.a.getStrokeWidth() / 2.0f);
        float paddingTop = getPaddingTop() + fMin + ((r6 - r3) / 2.0f) + (this.a.getStrokeWidth() / 2.0f);
        float width2 = getWidth() - paddingLeft;
        float height2 = getHeight() - paddingTop;
        canvas.drawLine(paddingLeft, paddingTop, width2, height2, this.a);
        canvas.save();
        canvas.rotate(90.0f, width, height);
        canvas.drawLine(paddingLeft, paddingTop, width2, height2, this.a);
        canvas.restore();
        float strokeWidth = this.a.getStrokeWidth() / 2.0f;
        canvas.save();
        int i = 1;
        do {
            canvas.drawCircle(paddingLeft, paddingTop, strokeWidth, this.b);
            canvas.rotate(90.0f, width, height);
            i++;
        } while (i < 5);
        canvas.restore();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenCloseButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.padding, com.ss.android.ugc.aweme.R.attr.__res_0x7f040463, com.ss.android.ugc.aweme.R.attr.__res_0x7f040464});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int color = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, com.ss.android.ugc.aweme.R.color.TextReverse));
        paint.setColor(color);
        paint2.setColor(color);
        paint.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(2, UIUtils.dip2Px(context, 2.0f)));
        typedArrayObtainStyledAttributes.recycle();
        setContentDescription("关闭，按钮");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float fDip2Px;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            if (mode2 == Integer.MIN_VALUE) {
                size = (int) UIUtils.dip2Px(getContext(), 16.0f);
                fDip2Px = UIUtils.dip2Px(getContext(), 16.0f);
                size2 = (int) fDip2Px;
            }
            size = (int) UIUtils.dip2Px(getContext(), 16.0f);
        } else if (mode != Integer.MIN_VALUE) {
            if (mode2 == Integer.MIN_VALUE) {
                fDip2Px = UIUtils.dip2Px(getContext(), 16.0f);
                size2 = (int) fDip2Px;
            }
        } else {
            size = (int) UIUtils.dip2Px(getContext(), 16.0f);
        }
        setMeasuredDimension(size, size2);
    }
}
