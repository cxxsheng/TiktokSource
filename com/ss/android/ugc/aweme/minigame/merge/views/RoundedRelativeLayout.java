package com.ss.android.ugc.aweme.minigame.merge.views;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class RoundedRelativeLayout extends RelativeLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public final RectF e;
    public final float[] f;
    public final Path g;
    public final Paint h;
    public final PorterDuffXfermode i;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.RoundedRelativeLayout", "com_ss_android_ugc_aweme_minigame_merge_views_RoundedRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        if (this.a == 0 && this.c == 0 && this.b == 0 && this.d == 0) {
            super.draw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(this.e, this.h);
        this.g.reset();
        this.g.addRoundRect(this.e, this.f, Path.Direction.CW);
        canvas.drawPath(this.g, this.h);
        this.h.setXfermode(this.i);
        canvas.saveLayer(this.e, this.h);
        super.draw(canvas);
        this.h.setXfermode(null);
        this.h.setColorFilter(null);
        canvas.restoreToCount(iSaveLayer);
    }

    public RoundedRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.e = new RectF();
        this.f = new float[]{f, f, f, f, f, f, f, f};
        this.g = new Path();
        this.h = new Paint(1);
        this.i = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408fa, R.attr.__res_0x7f0408fb, R.attr.__res_0x7f0408fc, R.attr.__res_0x7f0408fd, R.attr.__res_0x7f0408fe}, 0, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.a = dimensionPixelSize2;
        this.b = dimensionPixelSize3;
        this.c = dimensionPixelSize4;
        this.d = dimensionPixelSize5;
        float f = dimensionPixelSize2;
        float f2 = dimensionPixelSize4;
        float f3 = dimensionPixelSize5;
        float f4 = dimensionPixelSize3;
        if (dimensionPixelSize3 > 0 || dimensionPixelSize2 > 0 || dimensionPixelSize4 > 0 || dimensionPixelSize5 > 0) {
            setWillNotDraw(false);
        }
        invalidate();
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if ((this.a != 0 || this.c != 0 || this.d != 0 || this.b != 0) && getWidth() != 0 && getHeight() != 0) {
            this.e.set(0.0f, 0.0f, getWidth() * 1.0f, getHeight() * 1.0f);
        }
    }
}
