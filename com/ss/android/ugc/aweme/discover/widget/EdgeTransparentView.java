package com.ss.android.ugc.aweme.discover.widget;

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
import com.ss.android.ugc.aweme.discover.absettings.FilterGradientBgOptimize;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EdgeTransparentView extends FrameLayout {
    public Paint a;
    public final int b;
    public float c;
    public float d;
    public float e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public float j;
    public float k;
    public final int[] l;

    /* renamed from: m, reason: collision with root package name */
    public final float[] f9554m;

    public final float getDrawOffset() {
        return this.e;
    }

    public final void LIZ() {
        Paint paint = this.a;
        Intrinsics.checkNotNull(paint);
        float f = this.e;
        paint.setShader(new LinearGradient(0.0f, f, 0.0f, this.c + f, this.l, this.f9554m, Shader.TileMode.CLAMP));
    }

    public final void setDrawOffset(float f) {
        this.e = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.EdgeTransparentView", "com_ss_android_ugc_aweme_discover_widget_EdgeTransparentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdgeTransparentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 4;
        this.f = 1;
        this.g = 2;
        this.h = 4;
        this.i = 8;
        this.l = new int[]{-1, 0};
        this.f9554m = new float[]{0.0f, 1.0f};
        Paint paint = new Paint(1);
        this.a = paint;
        Intrinsics.checkNotNull(paint);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.a;
        Intrinsics.checkNotNull(paint2);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040577, R.attr.__res_0x7f040578, R.attr.__res_0x7f040579});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (FilterGradientBgOptimize.LIZ()) {
            this.e = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            this.c = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        int iSaveLayer = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        boolean zDrawChild = super.drawChild(canvas2, child, j);
        int i = this.b;
        if (i == 0 || (i & this.f) != 0) {
            float f = this.j;
            float f2 = this.d;
            Paint paint = this.a;
            Intrinsics.checkNotNull(paint);
            canvas2.drawRect(0.0f, 0.0f, f, f2, paint);
        }
        int i2 = this.b;
        if (i2 == 0 || (i2 & this.g) != 0) {
            int iSave = canvas2.save();
            float f3 = 2;
            canvas2.rotate(180.0f, this.j / f3, this.k / f3);
            float f4 = this.j;
            float f5 = this.d;
            Paint paint2 = this.a;
            Intrinsics.checkNotNull(paint2);
            canvas2.drawRect(0.0f, 0.0f, f4, f5, paint2);
            canvas2.restoreToCount(iSave);
        }
        float f6 = 2;
        float f7 = (this.k - this.j) / f6;
        int i3 = this.b;
        if (i3 == 0 || (i3 & this.h) != 0) {
            int iSave2 = canvas2.save();
            canvas2.rotate(90.0f, this.j / f6, this.k / f6);
            canvas2.translate(0.0f, f7);
            float f8 = this.e;
            float f9 = this.j + f7;
            float f10 = f8 + this.d;
            Paint paint3 = this.a;
            Intrinsics.checkNotNull(paint3);
            canvas2.drawRect(-f7, f8, f9, f10, paint3);
            canvas2.restoreToCount(iSave2);
        }
        int i4 = this.b;
        if (i4 == 0 || (i4 & this.i) != 0) {
            int iSave3 = canvas2.save();
            canvas2.rotate(270.0f, this.j / f6, this.k / f6);
            canvas2.translate(0.0f, f7);
            float f11 = this.j + f7;
            float f12 = this.d;
            Paint paint4 = this.a;
            Intrinsics.checkNotNull(paint4);
            canvas2 = canvas2;
            canvas2.drawRect(-f7, 0.0f, f11, f12, paint4);
            canvas2.restoreToCount(iSave3);
        }
        canvas2.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ();
        this.j = getWidth();
        this.k = getHeight();
    }
}
