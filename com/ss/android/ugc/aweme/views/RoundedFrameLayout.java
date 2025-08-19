package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import X.C10835045m;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes23.dex */
public class RoundedFrameLayout extends FrameLayout {
    public int a;
    public final int b;

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public RoundedFrameLayout(Context context) {
        this(context, null);
    }

    public void setRadius(int i) {
        this.a = i;
        LIZ(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.RoundedFrameLayout", "com_ss_android_ugc_aweme_views_RoundedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public RoundedFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void LIZ(final int i, final int i2) {
        setClipToOutline(true);
        if (this.b > 0) {
            final float f = this.b;
            setOutlineProvider(new ViewOutlineProvider(f, i, i2) { // from class: X.07Y7
                public final float LIZ;
                public final int LIZIZ;
                public final int LIZJ;

                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    outline.setRoundRect(new Rect(0, 0, (int) (this.LIZIZ + this.LIZ), this.LIZJ), this.LIZ);
                }

                {
                    this.LIZ = f;
                    this.LIZIZ = i;
                    this.LIZJ = i2;
                }
            });
        } else {
            setOutlineProvider(new C10835045m(this.a, i, i2));
        }
    }

    public RoundedFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040837, R.attr.rounded_radius}, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        } else if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ(i, i2);
    }
}
