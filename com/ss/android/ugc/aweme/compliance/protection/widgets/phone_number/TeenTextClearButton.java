package com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TeenTextClearButton extends View {
    public final Paint a;
    public final Paint b;

    public final void setButtonBackgroundColor(int i) {
        this.a.setColor(i);
    }

    public final void setCrossLineColor(int i) {
        this.b.setColor(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.pho54.TeenTextClearButton", "com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenTextClearButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.b.setStrokeWidth(UIUtils.dip2Px(getContext(), 1.35f));
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        float f = ((width - paddingLeft) / 2.0f) + paddingLeft;
        float height = (((getHeight() - getPaddingBottom()) - paddingTop) / 2.0f) + paddingTop;
        float fMin = Math.min(r5, r1) / 2.0f;
        float f2 = fMin / 2.0f;
        canvas.drawCircle(f, height, fMin, this.a);
        canvas.save();
        canvas.rotate(45.0f, f, height);
        canvas.drawLine(f, height - f2, f, height + f2, this.b);
        canvas.drawLine(f - f2, height, f + f2, height, this.b);
        canvas.restore();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenTextClearButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0402f4, R.attr.__res_0x7f040463});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setButtonBackgroundColor(typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823")));
        setCrossLineColor(typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, android.R.color.white)));
        typedArrayObtainStyledAttributes.recycle();
        setContentDescription("清空, 按钮");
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
