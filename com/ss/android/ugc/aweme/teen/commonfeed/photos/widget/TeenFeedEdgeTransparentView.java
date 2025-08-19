package com.ss.android.ugc.aweme.teen.commonfeed.photos.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class TeenFeedEdgeTransparentView extends FrameLayout {
    public Paint a;
    public int b;
    public float c;
    public float d;
    public float e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final int[] f12928m;
    public final float[] n;

    public void setDrawSize(float f) {
        this.c = f;
        invalidate();
    }

    public void setLeftDrawSize(float f) {
        this.d = f;
        invalidate();
    }

    public void setRightDrawSize(float f) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ph.w.TeenFeedEdgeTransparentView", "com_ss_android_ugc_aweme_teen_commonfeed_photos_widget_TeenFeedEdgeTransparentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TeenFeedEdgeTransparentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f = 1;
        this.g = 2;
        this.h = 4;
        this.i = 8;
        this.j = 16;
        this.f12928m = new int[]{-1, 0};
        this.n = new float[]{0.0f, 1.0f};
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040d7d, R.attr.__res_0x7f040d7e});
        this.b = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.c = typedArrayObtainStyledAttributes.getDimension(1, UIUtils.dip2Px(getContext(), 0.0f));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if ((this.b & this.j) != 0) {
            return super.drawChild(canvas, view, j);
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        boolean zDrawChild = super.drawChild(canvas, view, j);
        int i = this.b;
        if (i == 0 || (i & this.f) != 0) {
            canvas.drawRect(0.0f, -3.0f, this.k, this.c, this.a);
        }
        int i2 = this.b;
        if (i2 == 0 || (i2 & this.g) != 0) {
            int iSave = canvas.save();
            canvas.rotate(180.0f, this.k / 2, this.l / 2);
            canvas.drawRect(0.0f, -3.0f, this.k, this.c, this.a);
            canvas.restoreToCount(iSave);
        }
        int i3 = (this.l - this.k) / 2;
        int i4 = this.b;
        if (i4 == 0 || (i4 & this.h) != 0) {
            int iSave2 = canvas.save();
            canvas.rotate(90.0f, this.k / 2, this.l / 2);
            canvas.translate(0.0f, i3);
            float f = this.c;
            float f2 = this.e;
            if (f2 > 0.0f) {
                this.a.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f2, this.f12928m, this.n, Shader.TileMode.CLAMP));
            } else {
                f2 = f;
            }
            canvas.drawRect(-i3, -3.0f, this.k + i3, f2, this.a);
            canvas.restoreToCount(iSave2);
        }
        int i5 = this.b;
        if (i5 == 0 || (i5 & this.i) != 0) {
            int iSave3 = canvas.save();
            canvas.rotate(270.0f, this.k / 2, this.l / 2);
            canvas.translate(0.0f, i3);
            float f3 = this.c;
            float f4 = this.d;
            if (f4 > 0.0f) {
                this.a.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f4, this.f12928m, this.n, Shader.TileMode.CLAMP));
            } else {
                f4 = f3;
            }
            canvas.drawRect(-i3, -3.0f, this.k + i3, f4, this.a);
            canvas.restoreToCount(iSave3);
        }
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.c, this.f12928m, this.n, Shader.TileMode.CLAMP));
        this.k = getWidth();
        this.l = getHeight();
    }
}
