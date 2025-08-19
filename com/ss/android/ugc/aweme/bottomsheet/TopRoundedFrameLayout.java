package com.ss.android.ugc.aweme.bottomsheet;

import X.C04G8;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class TopRoundedFrameLayout extends FrameLayout {
    public Path a;
    public final int b;
    public int c;

    public void setRadius(int i) {
        this.c = i;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.c > 0) {
            setClipToOutline(true);
            setOutlineProvider(new C04G8(this.c, measuredWidth, measuredHeight));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bot2.TopRoundedFrameLayout", "com_ss_android_ugc_aweme_bottomsheet_TopRoundedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.b > 0) {
            if (this.a == null) {
                int width = getWidth();
                int height = getHeight();
                if (width > 0 && height > 0) {
                    Path path = new Path();
                    this.a = path;
                    RectF rectF = new RectF(0.0f, 0.0f, width, height);
                    int i = this.b;
                    path.addRoundRect(rectF, new float[]{i, i, i, i, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
                }
            }
            if (this.a != null) {
                canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                canvas.clipPath(this.a);
            }
            super.dispatchDraw(canvas);
            return;
        }
        super.dispatchDraw(canvas);
    }

    public TopRoundedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04011d, R.attr.__res_0x7f040e11}, 0, 0);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        } else if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.b <= 0 && this.c > 0) {
            setClipToOutline(true);
            setOutlineProvider(new C04G8(this.c, i, i2));
        }
    }
}
