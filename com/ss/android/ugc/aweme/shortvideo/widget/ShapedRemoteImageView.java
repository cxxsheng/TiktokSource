package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C04FX;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.Arrays;

/* loaded from: classes12.dex */
public class ShapedRemoteImageView extends RemoteImageView {
    public int a;
    public float b;
    public int c;
    public float d;
    public boolean e;
    public Shape f;
    public Shape g;
    public Paint h;
    public Paint i;
    public Paint j;
    public Bitmap k;
    public PorterDuffXfermode l;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.k == null) {
            LJIIL();
        }
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.k;
        if (bitmap != null) {
            bitmap.recycle();
            this.k = null;
        }
        ImageStopLossLanect.clearImage(this);
    }

    public final void LJIIL() {
        if (this.d <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth != 0 && measuredHeight != 0) {
            Bitmap bitmap = this.k;
            if (bitmap != null) {
                bitmap.recycle();
                this.k = null;
            }
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.k);
            Paint paint = new Paint(1);
            paint.setColor(this.c);
            canvas.drawRect(new RectF(0.0f, 0.0f, measuredWidth, measuredHeight), paint);
        }
    }

    public void setExtension(C04FX c04fx) {
        requestLayout();
    }

    public void setShapeMode(int i) {
        LJIILIIL(this.b, i);
    }

    public void setShapeRadius(float f) {
        LJIILIIL(f, this.a);
    }

    public void setStrokeColor(int i) {
        LJIILLIIL(this.d, i);
    }

    public void setStrokeWidth(float f) {
        LJIILLIIL(f, this.c);
    }

    public ShapedRemoteImageView(Context context) {
        super(context);
        this.c = 637534208;
        LJI(null);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.ShapedRemoteImageView", "com_ss_android_ugc_aweme_shortvideo_widget_ShapedRemoteImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Shape shape;
        super.onDraw(canvas);
        if (this.d > 0.0f && this.g != null && this.k != null) {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null, 31);
            this.i.setXfermode(null);
            canvas.drawBitmap(this.k, 0.0f, 0.0f, this.i);
            float f = this.d;
            canvas.translate(f, f);
            if (this.l == null) {
                this.l = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            }
            this.i.setXfermode(this.l);
            this.g.draw(canvas, this.i);
            canvas.restoreToCount(iSaveLayer);
        }
        int i = this.a;
        if ((i != 1 && i != 2) || (shape = this.f) == null) {
            return;
        }
        shape.draw(canvas, this.h);
    }

    public final void LJI(AttributeSet attributeSet) {
        setLayerType(2, null);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040b43, R.attr.__res_0x7f040c27, R.attr.__res_0x7f040d15, R.attr.__res_0x7f040d16});
            this.a = typedArrayObtainStyledAttributes.getInt(1, 0);
            this.b = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            this.d = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
            this.c = typedArrayObtainStyledAttributes.getColor(2, this.c);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint(1);
        this.h = paint;
        paint.setFilterBitmap(true);
        this.h.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.h.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        Paint paint2 = new Paint(1);
        this.i = paint2;
        paint2.setFilterBitmap(true);
        this.i.setColor(ViewCompat.MEASURED_STATE_MASK);
        Paint paint3 = new Paint(1);
        this.j = paint3;
        paint3.setFilterBitmap(true);
        this.j.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.j.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        new Path();
    }

    public ShapedRemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 637534208;
        LJI(attributeSet);
    }

    public final void LJIILIIL(float f, int i) {
        boolean z;
        if (this.a == i && this.b == f) {
            z = false;
        } else {
            z = true;
        }
        this.e = z;
        if (z) {
            this.a = i;
            this.b = f;
            this.f = null;
            this.g = null;
            requestLayout();
        }
    }

    public final void LJIILLIIL(float f, int i) {
        float f2 = this.d;
        if (f2 <= 0.0f) {
            return;
        }
        if (f2 != f) {
            this.d = f;
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Shape shape = this.g;
            float f3 = this.d * 2.0f;
            shape.resize(measuredWidth - f3, measuredHeight - f3);
            postInvalidate();
        }
        if (this.c != i) {
            this.c = i;
            LJIIL();
            postInvalidate();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || this.e) {
            this.e = false;
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (this.a == 2) {
                this.b = Math.min(measuredWidth, measuredHeight) / 2.0f;
            }
            if (this.f == null || this.b != 0.0f) {
                float[] fArr = new float[8];
                Arrays.fill(fArr, this.b);
                this.f = new RoundRectShape(fArr, null, null);
                this.g = new RoundRectShape(fArr, null, null);
            }
            float f = measuredWidth;
            float f2 = measuredHeight;
            this.f.resize(f, f2);
            Shape shape = this.g;
            float f3 = this.d * 2.0f;
            shape.resize(f - f3, f2 - f3);
            LJIIL();
        }
    }
}
