package com.ss.android.ugc.aweme.commerce.sdk.widget;

import X.C0XNL;
import X.C10826045d;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class TopRoundRelativeLayout extends RelativeLayout {
    public int a;
    public C10826045d b;

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public void setBorderRadius(int i) {
        LIZ(getWidth(), getHeight());
        this.a = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.TopRoundRelativeLayout", "com_ss_android_ugc_aweme_commerce_sdk_widget_TopRoundRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TopRoundRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040837, R.attr.rounded_radius}, 0, 0);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void LIZ(int i, int i2) {
        if (this.a > 0) {
            if (this.b == null) {
                this.b = new C10826045d();
            }
            setClipToOutline(true);
            C10826045d c10826045d = this.b;
            c10826045d.LIZ = this.a;
            c10826045d.LIZIZ = i;
            c10826045d.LIZJ = i2;
            setOutlineProvider(c10826045d);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ(i, i2);
    }
}
