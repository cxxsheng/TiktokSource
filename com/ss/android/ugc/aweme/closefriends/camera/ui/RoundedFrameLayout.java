package com.ss.android.ugc.aweme.closefriends.camera.ui;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class RoundedFrameLayout extends FrameLayout {
    public Path a;
    public final int b;
    public final float[] c;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i = this.b;
        if (i != 0) {
            if (this.a == null && i > 0) {
                int width = getWidth();
                int height = getHeight();
                if (width > 0 && height > 0) {
                    Path path = new Path();
                    this.a = path;
                    path.addRoundRect(new RectF(0.0f, 0.0f, width, height), this.c, Path.Direction.CW);
                }
            }
            Path path2 = this.a;
            if (path2 != null) {
                canvas.clipPath(path2);
            }
            super.draw(canvas);
            return;
        }
        super.draw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.cam1.ui.RoundedFrameLayout", "com_ss_android_ugc_aweme_closefriends_camera_ui_RoundedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public RoundedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.radius, com.ss.android.ugc.aweme.R.attr.__res_0x7f04093b, com.ss.android.ugc.aweme.R.attr.roundBottomLeft, com.ss.android.ugc.aweme.R.attr.roundBottomRight, com.ss.android.ugc.aweme.R.attr.roundTopLeft, com.ss.android.ugc.aweme.R.attr.roundTopRight, com.ss.android.ugc.aweme.R.attr.roundedCornerRadius, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e08}, 0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0);
        this.b = dimensionPixelOffset;
        boolean z = typedArrayObtainStyledAttributes.getBoolean(4, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(5, true);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        float f = dimensionPixelOffset;
        float[] fArr = {f, f, f, f, f, f, f, f};
        this.c = fArr;
        if (!z) {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
        }
        if (!z2) {
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
        }
        if (!z3) {
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
        }
        if (!z4) {
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
        }
    }
}
