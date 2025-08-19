package com.ss.android.ugc.aweme.feed.ui;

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
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;

/* loaded from: classes12.dex */
public class EdgeTransparentView extends FrameLayout {
    public Paint a;
    public int b;
    public float c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public int h;
    public int i;
    public final int[] j;
    public final float[] k;

    public void LIZ() {
        this.a.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.c, this.j, this.k, Shader.TileMode.CLAMP));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.EdgeTransparentView", "com_ss_android_ugc_aweme_feed_ui_EdgeTransparentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public EdgeTransparentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EdgeTransparentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = 1;
        this.e = 1 << 1;
        this.f = 1 << 2;
        this.g = 1 << 3;
        this.j = new int[]{-1, 0};
        this.k = new float[]{0.0f, 1.0f};
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040577, R.attr.__res_0x7f040578, R.attr.__res_0x7f040579});
        this.b = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.c = typedArrayObtainStyledAttributes.getDimension(2, UnitUtils.dp2px(20.0d));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        boolean zDrawChild = super.drawChild(canvas, view, j);
        int i = this.b;
        if (i == 0 || (i & this.d) != 0) {
            canvas.drawRect(0.0f, 0.0f, this.h, this.c, this.a);
        }
        int i2 = this.b;
        if (i2 == 0 || (i2 & this.e) != 0) {
            int iSave = canvas.save();
            canvas.rotate(180.0f, this.h / 2.0f, this.i / 2.0f);
            canvas.drawRect(0.0f, 0.0f, this.h, this.c, this.a);
            canvas.restoreToCount(iSave);
        }
        float f = (this.i - this.h) / 2.0f;
        int i3 = this.b;
        if (i3 == 0 || (i3 & this.f) != 0) {
            int iSave2 = canvas.save();
            canvas.rotate(270.0f, this.h / 2.0f, this.i / 2.0f);
            canvas.translate(0.0f, f);
            canvas.drawRect(0.0f - f, 0.0f, this.h + f, this.c, this.a);
            canvas.restoreToCount(iSave2);
        }
        int i4 = this.b;
        if (i4 == 0 || (i4 & this.g) != 0) {
            int iSave3 = canvas.save();
            canvas.rotate(90.0f, this.h / 2.0f, this.i / 2.0f);
            canvas.translate(0.0f, f);
            canvas.drawRect(0.0f - f, 0.0f, this.h + f, this.c, this.a);
            canvas.restoreToCount(iSave3);
        }
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ();
        this.h = getWidth();
        this.i = getHeight();
    }
}
