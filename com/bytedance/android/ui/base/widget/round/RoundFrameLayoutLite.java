package com.bytedance.android.ui.base.widget.round;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class RoundFrameLayoutLite extends FrameLayout {
    public final Path a;
    public final RectF b;
    public final float[] c;
    public float d;
    public float e;
    public float f;
    public float g;

    public final float getLeftBottomRadius() {
        return this.f;
    }

    public final float getLeftTopRadius() {
        return this.d;
    }

    public final float getRightBottomRadius() {
        return this.g;
    }

    public final float getRightTopRadius() {
        return this.e;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
    }

    public final void setLeftBottomRadius(float f) {
        this.f = f;
        invalidate();
    }

    public final void setLeftTopRadius(float f) {
        this.d = f;
        invalidate();
    }

    public final void setRightBottomRadius(float f) {
        this.g = f;
        invalidate();
    }

    public final void setRightTopRadius(float f) {
        this.e = f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.ui.ba.w.round.RoundFrameLayoutLite", "com_bytedance_android_ui_base_widget_round_RoundFrameLayoutLite_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.a.reset();
        this.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        float[] fArr = this.c;
        float f = this.d;
        fArr[0] = f;
        fArr[1] = f;
        float f2 = this.e;
        fArr[2] = f2;
        fArr[3] = f2;
        float f3 = this.f;
        fArr[4] = f3;
        fArr[5] = f3;
        float f4 = this.g;
        fArr[6] = f4;
        fArr[7] = f4;
        this.a.addRoundRect(this.b, fArr, Path.Direction.CW);
        canvas.clipPath(this.a);
        super.draw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundFrameLayoutLite(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Path();
        this.b = new RectF();
        this.c = new float[8];
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0406d9, R.attr.__res_0x7f040832, R.attr.__res_0x7f040978, R.attr.__res_0x7f040b13});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            setLeftTopRadius(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
            setRightTopRadius(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
            setLeftBottomRadius(typedArrayObtainStyledAttributes.getDimension(1, 0.0f));
            setRightBottomRadius(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
            typedArrayObtainStyledAttributes.recycle();
        }
        setWillNotDraw(false);
    }
}
