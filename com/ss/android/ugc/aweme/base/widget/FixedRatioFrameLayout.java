package com.ss.android.ugc.aweme.base.widget;

import X.C0XNL;
import X.C838950Wos;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public class FixedRatioFrameLayout extends FrameLayout {
    public int a;
    public float b;
    public final C838950Wos c;
    public float d;
    public boolean e;
    public int f;

    public FixedRatioFrameLayout() {
        throw null;
    }

    public int getMode() {
        return this.a;
    }

    public float getWhRatio() {
        return this.b;
    }

    public void setMode(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("mode must be either FIXED_HEIGHT or FIXED_WIDTH");
        }
        if (this.a != i) {
            this.a = i;
            requestLayout();
        }
    }

    public void setWhRatio(float f) {
        if (f >= 0.0f) {
            if (this.b != f) {
                this.b = f;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("whRatio must be positive.");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.w.FixedRatioFrameLayout", "com_ss_android_ugc_aweme_base_widget_FixedRatioFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setFixRadius(float f) {
        if (f >= 0.0f && this.c != null && this.d != f) {
            this.d = f;
            if (!getClipToOutline()) {
                setClipToOutline(true);
            }
            C838950Wos c838950Wos = this.c;
            c838950Wos.LIZ = f;
            setOutlineProvider(c838950Wos);
        }
    }

    public FixedRatioFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void LIZ(int i, int i2) {
        setWhRatio(i / i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i2) - getPaddingBottom()) - getPaddingTop();
        if (this.a == 0) {
            i = View.MeasureSpec.makeMeasureSpec((int) ((size2 * this.b) + 0.5f), 1073741824);
        } else {
            if (this.e) {
                if (size == 0) {
                    i3 = this.f;
                } else {
                    i3 = (int) ((size / this.b) + 0.5f);
                    this.f = i3;
                }
            } else {
                i3 = (int) ((size / this.b) + 0.5f);
            }
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public FixedRatioFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040608, R.attr.__res_0x7f040f10}, i, 0);
        this.a = typedArrayObtainStyledAttributes.getInteger(0, 1);
        this.b = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.c = new C838950Wos();
    }
}
