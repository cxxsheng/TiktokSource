package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.util.ColorUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class GradientAlphaSmartImageView extends SmartImageView {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final Paint g;
    public final Matrix h;
    public final RectF i;
    public final Rect j;
    public final Rect k;
    public LinearGradient l;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ui.GradientAlphaSmartImageView", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_ui_GradientAlphaSmartImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        LinearGradient linearGradient;
        Rect bounds;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (getDrawable() == null) {
            return;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        this.h.reset();
        canvas.getClipBounds(this.j);
        this.i.set(this.j);
        this.h.postTranslate(getPaddingStart(), getPaddingTop());
        Matrix imageMatrix = getImageMatrix();
        if (imageMatrix != null) {
            this.h.postConcat(imageMatrix);
        }
        Matrix matrix = this.h;
        matrix.invert(matrix);
        this.h.mapRect(this.i);
        this.i.roundOut(this.j);
        canvas.translate(getPaddingStart(), getPaddingTop());
        Matrix imageMatrix2 = getImageMatrix();
        if (imageMatrix2 != null) {
            canvas.concat(imageMatrix2);
        }
        Drawable drawable = getDrawable();
        if (drawable != null && (bounds = drawable.getBounds()) != null) {
            Rect rect = this.j;
            rect.left = Math.max(rect.left, bounds.left);
            Rect rect2 = this.j;
            rect2.top = Math.max(rect2.top, bounds.top);
            Rect rect3 = this.j;
            rect3.right = Math.min(rect3.right, bounds.right);
            Rect rect4 = this.j;
            rect4.bottom = Math.min(rect4.bottom, bounds.bottom);
        }
        Rect rect5 = this.j;
        Paint paint = this.g;
        if (Intrinsics.areEqual(rect5, this.k) && (linearGradient = this.l) != null) {
            Intrinsics.checkNotNull(linearGradient);
        } else {
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(rect5.right - rect5.left, getWidth()), 0);
            int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(rect5.bottom - rect5.top, getHeight()), 0);
            float f = rect5.left;
            float f2 = iCoerceAtLeast;
            float f3 = (this.a * f2) + f;
            float f4 = rect5.top;
            float f5 = iCoerceAtLeast2;
            linearGradient = new LinearGradient(f3, (this.b * f5) + f4, (f2 * this.c) + f, f4 + (f5 * this.d), ColorUtil.getColorWithAlpha(this.e, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(this.f, ViewCompat.MEASURED_STATE_MASK), Shader.TileMode.CLAMP);
            this.l = linearGradient;
            this.k.set(rect5);
        }
        paint.setShader(linearGradient);
        canvas.drawRect(rect5, paint);
        canvas.restoreToCount(saveCount);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientAlphaSmartImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientAlphaSmartImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = 1.0f;
        Paint paint = new Paint(1);
        paint.setDither(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.g = paint;
        this.h = new Matrix();
        this.i = new RectF();
        this.j = new Rect();
        this.k = new Rect();
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040931, R.attr.__res_0x7f040933, R.attr.__res_0x7f040934, R.attr.__res_0x7f040938, R.attr.__res_0x7f04093a, R.attr.__res_0x7f04093c});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getFloat(4, 0.0f);
        this.b = typedArrayObtainStyledAttributes.getFloat(5, 0.0f);
        this.c = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
        this.d = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        this.e = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        this.f = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }
}
