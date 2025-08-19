package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public class VHeadView extends AppCompatImageView {
    public int a;
    public Bitmap b;
    public Boolean c;
    public int d;
    public Bitmap e;
    public boolean f;
    public final Paint g;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public void setAuthor(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }

    public void setVResId(int i) {
        if (this.a == i) {
            return;
        }
        this.a = i;
        this.b = null;
        invalidate();
    }

    public void setVAble(boolean z) {
        if (this.c.booleanValue() == z) {
            return;
        }
        this.c = Boolean.valueOf(z);
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.VHeadView", "com_bytedance_android_livesdk_widget_VHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmapDecodeResource;
        Bitmap bitmapDecodeResource2;
        super.onDraw(canvas);
        if (!this.c.booleanValue() && !this.f) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int iMin = Math.min(width, height);
        if (this.c.booleanValue()) {
            if (this.b == null && (bitmapDecodeResource2 = BitmapFactory.decodeResource(getResources(), this.a)) != null) {
                this.b = bitmapDecodeResource2;
            }
            Bitmap bitmap = this.b;
            if (bitmap != null) {
                int width2 = iMin - bitmap.getWidth();
                int height2 = iMin - this.b.getHeight();
                if (width > height) {
                    width2 += (width - height) / 2;
                } else {
                    height2 += (height - width) / 2;
                }
                canvas.drawBitmap(this.b, width2, height2, this.g);
            }
        }
        if (this.f) {
            if (this.e == null && (bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), this.d)) != null) {
                this.e = bitmapDecodeResource;
            }
            Bitmap bitmap2 = this.e;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, (iMin - bitmap2.getWidth()) / 2, iMin - this.e.getHeight(), this.g);
            }
        }
    }

    public VHeadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = Boolean.FALSE;
        this.f = false;
        this.g = new Paint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040149, R.attr.__res_0x7f040ee7, R.attr.__res_0x7f040ee8});
        this.a = typedArrayObtainStyledAttributes.getResourceId(2, R.drawable.__res_0x7f086d16);
        this.c = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(1, false));
        this.d = typedArrayObtainStyledAttributes.getResourceId(0, R.drawable.__res_0x7f085fc3);
        typedArrayObtainStyledAttributes.recycle();
    }
}
