package com.ss.android.ugc.aweme.im.sdk.chat.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes45.dex */
public class ShadowFrameLayout extends FrameLayout {
    public final Paint a;
    public final int b;
    public float c;
    public final float d;
    public final float e;
    public final int f;
    public final BlurMaskFilter g;
    public final RectF h;

    public void setRadius(float f) {
        this.c = f;
        requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.setShadowLayer(this.c, this.d, this.e, this.b);
        this.a.setColor(this.f);
        this.a.setMaskFilter(this.g);
        RectF rectF = this.h;
        float f = this.c;
        canvas.drawRoundRect(rectF, f, f, this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.ShadowFrameLayout", "com_ss_android_ugc_aweme_im_sdk_chat_view_ShadowFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.h.left = getPaddingLeft();
        this.h.right = getMeasuredWidth() - getPaddingRight();
        this.h.top = getPaddingTop();
        this.h.bottom = getMeasuredHeight() - getPaddingBottom();
    }

    public ShadowFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new Paint(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04034b, R.attr.__res_0x7f0406cd, R.attr.__res_0x7f0406e8, R.attr.__res_0x7f04096c, R.attr.__res_0x7f04096d, R.attr.__res_0x7f040c12, R.attr.__res_0x7f040c16, R.attr.__res_0x7f040c17, R.attr.__res_0x7f040c1c, R.attr.__res_0x7f040c1e, R.attr.__res_0x7f040c20, R.attr.__res_0x7f040c73});
        this.b = typedArrayObtainStyledAttributes.getColor(9, -7829368);
        this.f = typedArrayObtainStyledAttributes.getColor(11, 0);
        this.c = typedArrayObtainStyledAttributes.getDimension(10, 0.0f);
        this.d = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.e = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.g = new BlurMaskFilter(this.c, BlurMaskFilter.Blur.SOLID);
        typedArrayObtainStyledAttributes.recycle();
        setBackgroundColor(0);
        this.h = new RectF();
    }
}
