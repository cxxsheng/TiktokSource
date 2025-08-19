package com.ss.android.ugc.aweme.im.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShadowLinearLayout extends LinearLayout {
    public final Paint a;
    public final Paint b;
    public final int c;
    public int d;
    public final int e;
    public float f;
    public final float g;
    public final float h;
    public final float i;
    public final RectF j;
    public int k;

    public final int getBgColor() {
        return this.d;
    }

    public final void setBgColor(int i) {
        this.d = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.ShadowLinearLayout", "com_ss_android_ugc_aweme_im_widget_ShadowLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.a.setShadowLayer(this.f, this.h, this.i, this.c);
        this.a.setColor(this.d);
        RectF rectF = this.j;
        float f = this.g;
        canvas.drawRoundRect(rectF, f, f, this.a);
        this.b.setColor(this.e);
        this.b.setAlpha(this.k);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setStrokeWidth(UIUtils.dip2Px(getContext(), 0.5f));
        RectF rectF2 = this.j;
        float f2 = this.g;
        canvas.drawRoundRect(rectF2, f2, f2, this.b);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.j.left = getPaddingStart();
        this.j.right = getMeasuredWidth() - getPaddingEnd();
        this.j.top = getPaddingTop();
        this.j.bottom = getMeasuredHeight() - getPaddingBottom();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadowLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.j = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04034b, R.attr.__res_0x7f0406cd, R.attr.__res_0x7f0406e8, R.attr.__res_0x7f04096c, R.attr.__res_0x7f04096d, R.attr.__res_0x7f040c12, R.attr.__res_0x7f040c16, R.attr.__res_0x7f040c17, R.attr.__res_0x7f040c1c, R.attr.__res_0x7f040c1e, R.attr.__res_0x7f040c20, R.attr.__res_0x7f040c73});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.c = typedArrayObtainStyledAttributes.getColor(9, -7829368);
        this.d = typedArrayObtainStyledAttributes.getColor(11, 0);
        this.e = typedArrayObtainStyledAttributes.getColor(1, 0);
        this.g = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.f = typedArrayObtainStyledAttributes.getDimension(10, 0.0f);
        this.h = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.i = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        setBackgroundColor(0);
    }
}
