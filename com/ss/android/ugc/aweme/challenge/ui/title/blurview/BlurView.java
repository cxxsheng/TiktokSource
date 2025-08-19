package com.ss.android.ugc.aweme.challenge.ui.title.blurview;

import X.C04A9;
import X.C0XNL;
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
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;

/* loaded from: classes12.dex */
public class BlurView extends FrameLayout {
    public C04A9 a;
    public final Path b;
    public int c;
    public float d;
    public final float[] e;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        isHardwareAccelerated();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.getClass();
    }

    private void setBlurController(C04A9 c04a9) {
        this.a.getClass();
        this.a = c04a9;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.a.getClass();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.tit1.blu7.BlurView", "com_ss_android_ugc_aweme_challenge_ui_title_blurview_BlurView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        this.b.reset();
        this.b.addRoundRect(new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight()), this.e, Path.Direction.CW);
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            canvas.clipPath(this.b);
            this.a.getClass();
            canvas.drawColor(this.c);
            super.draw(canvas);
            canvas.restore();
            return;
        }
        if (isHardwareAccelerated()) {
            return;
        }
        super.draw(canvas);
    }

    public BlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new C04A9() { // from class: X.04A8
        };
        this.b = new Path();
        float[] fArr = new float[8];
        this.e = fArr;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04031e, R.attr.__res_0x7f04031f}, 0, 0);
        this.c = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.d = typedArrayObtainStyledAttributes.getDimension(1, UIUtils.dip2Px(getContext(), 2.0f));
        typedArrayObtainStyledAttributes.recycle();
        Arrays.fill(fArr, this.d);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.getClass();
    }
}
