package com.ss.android.ugc.aweme.pinch.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PinchRippleContainer extends FrameLayout {
    public final Path a;
    public final int b;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.PinchRippleContainer", "com_ss_android_ugc_aweme_pinch_ui_PinchRippleContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.b == 0) {
            Path path = this.a;
            path.lineTo(getWidth() * 0.56f, 0.0f);
            path.quadTo(getWidth(), getHeight() * 0.21f, getWidth(), getHeight() * 0.5f);
            path.quadTo(getWidth(), getHeight() * 0.78f, getWidth() * 0.56f, getHeight());
            path.lineTo(0.0f, getHeight());
            path.lineTo(0.0f, 0.0f);
        } else {
            Path path2 = this.a;
            path2.moveTo(getWidth() * 0.44f, 0.0f);
            path2.quadTo(0.0f, getHeight() * 0.21f, 0.0f, getHeight() * 0.5f);
            path2.quadTo(0.0f, getHeight() * 0.78f, getWidth() * 0.44f, getHeight());
            path2.lineTo(getWidth(), getHeight());
            path2.lineTo(getWidth(), 0.0f);
            path2.lineTo(getWidth() * 0.44f, 0.0f);
        }
        canvas.clipPath(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchRippleContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Path();
        setWillNotDraw(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404ef});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
