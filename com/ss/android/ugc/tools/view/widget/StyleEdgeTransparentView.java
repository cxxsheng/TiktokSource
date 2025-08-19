package com.ss.android.ugc.tools.view.widget;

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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;

/* loaded from: classes12.dex */
public class StyleEdgeTransparentView extends FrameLayout {
    public Paint a;
    public int b;
    public float c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public int i;
    public int j;
    public final int[] k;
    public final float[] l;

    public void setDrawSize(float f) {
        this.c = f;
        this.a.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.c, this.k, this.l, Shader.TileMode.CLAMP));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.StyleEdgeTransparentView", "com_ss_android_ugc_tools_view_widget_StyleEdgeTransparentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public StyleEdgeTransparentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = 1;
        this.e = 2;
        this.f = 4;
        this.g = 8;
        this.h = 16;
        this.k = new int[]{-1, 0};
        this.l = new float[]{0.0f, 1.0f};
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040d1a, R.attr.__res_0x7f040d1b});
        this.b = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.c = typedArrayObtainStyledAttributes.getDimension(1, UIUtils.dip2Px(getContext(), 20.0f));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        boolean zDrawChild = super.drawChild(canvas, view, j);
        int i = this.b;
        if (i == 0 || (i & this.d) != 0) {
            canvas.drawRect(0.0f, -3.0f, this.i, this.c, this.a);
        }
        int i2 = this.b;
        if (i2 == 0 || (i2 & this.e) != 0) {
            int iSave = canvas.save();
            canvas.rotate(180.0f, this.i / 2, this.j / 2);
            canvas.drawRect(0.0f, -3.0f, this.i, this.c, this.a);
            canvas.restoreToCount(iSave);
        }
        int i3 = (this.j - this.i) / 2;
        int i4 = this.b;
        if (i4 == 0 || (i4 & this.f) != 0) {
            int iSave2 = canvas.save();
            canvas.rotate(90.0f, this.i / 2, this.j / 2);
            canvas.translate(0.0f, i3);
            canvas.drawRect(-i3, -3.0f, this.i + i3, this.c, this.a);
            canvas.restoreToCount(iSave2);
        }
        int i5 = this.b;
        if (i5 == 0 || (i5 & this.g) != 0) {
            int iSave3 = canvas.save();
            canvas.rotate(270.0f, this.i / 2, this.j / 2);
            canvas.translate(0.0f, i3);
            canvas.drawRect(-i3, -3.0f, this.i + i3, this.c, this.a);
            canvas.restoreToCount(iSave3);
        }
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.c, this.k, this.l, Shader.TileMode.CLAMP));
        this.i = getWidth();
        this.j = getHeight();
    }
}
