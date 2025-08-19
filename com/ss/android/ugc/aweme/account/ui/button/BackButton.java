package com.ss.android.ugc.aweme.account.ui.button;

import X.C0XNL;
import android.R;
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
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BackButton extends View {
    public final Paint a;

    public final void setLineColor(int i) {
        this.a.setColor(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ui.but.BackButton", "com_ss_android_ugc_aweme_account_ui_button_BackButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        float fMin = Math.min((getHeight() - getPaddingTop()) - getPaddingBottom(), (getWidth() - getPaddingLeft()) - getPaddingRight());
        float f = (r3 - r1) / 2.0f;
        float paddingLeft = getPaddingLeft() + (0.125f * fMin) + f;
        float height = getHeight() / 2.0f;
        float paddingTop = getPaddingTop() + (0.16666667f * fMin) + ((r6 - r1) / 2.0f);
        float width = ((getWidth() - getPaddingRight()) - (fMin * 0.5416667f)) - f;
        canvas.drawLine(paddingLeft, height, width, paddingTop, this.a);
        canvas.drawLine(paddingLeft, height, width, getHeight() - paddingTop, this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        paint.setStrokeJoin(Paint.Join.ROUND);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.padding, com.ss.android.ugc.aweme.R.attr.__res_0x7f040463, com.ss.android.ugc.aweme.R.attr.__res_0x7f040464});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setLineColor(typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, com.ss.android.ugc.aweme.R.color.TextReverse)));
        paint.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(2, UIUtils.dip2Px(context, 2.0f)));
        typedArrayObtainStyledAttributes.recycle();
        setContentDescription(context.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f115473));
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
