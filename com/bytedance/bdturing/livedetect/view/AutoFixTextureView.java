package com.bytedance.bdturing.livedetect.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public class AutoFixTextureView extends TextureView {
    public int a;
    public int b;
    public final float c;
    public int d;
    public int e;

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
                CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.v.AutoFixTextureView", "com_bytedance_bdturing_livedetect_view_AutoFixTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AutoFixTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040f11});
        this.c = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i4 = this.b;
        if (i4 != 0 && (i3 = this.a) != 0) {
            if (size < (size2 * i3) / i4) {
                setMeasuredDimension(size, (i4 * size) / i3);
                return;
            } else {
                setMeasuredDimension((i3 * size2) / i4, size2);
                return;
            }
        }
        float f = this.c;
        if (f > 0.0f) {
            if (size > 0) {
                size2 = (int) (size / f);
            } else if (size2 > 0) {
                size = (int) (size2 * f);
            }
        }
        setMeasuredDimension(size, size2);
    }

    public final void LIZ(int i, int i2) {
        this.a = i;
        this.b = i2;
        Size size = new Size(i, i2);
        if (getContext() != null && size.getWidth() != 0 && size.getHeight() != 0 && Math.round(((size.getWidth() * 1.0f) / size.getHeight()) * 100.0f) / 100.0f != Math.round(((this.d * 1.0f) / this.e) * 100.0f) / 100.0f) {
            Matrix matrix = new Matrix();
            RectF rectF = new RectF(0.0f, 0.0f, this.d, this.e);
            RectF rectF2 = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
            float fCenterX = rectF.centerX();
            float fCenterY = rectF.centerY();
            rectF2.offset(fCenterX - rectF2.centerX(), fCenterY - rectF2.centerY());
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            float fMin = (Math.min(this.d, this.e) * 1.0f) / Math.min(size.getWidth(), size.getHeight());
            float height = ((size.getHeight() * fMin) / 2.0f) - (this.e / 2);
            float width = ((size.getWidth() * fMin) / 2.0f) - (this.d / 2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("=====>configureTransform:offsetY=");
            sb.append(height);
            sb.append(":offSetX=");
            sb.append(width);
            StringBuilderCache.release(sb);
            matrix.postScale(fMin, fMin, fCenterX, fCenterY);
            matrix.postTranslate(width, height);
            setTransform(matrix);
        }
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.d = i;
        this.e = i2;
    }
}
