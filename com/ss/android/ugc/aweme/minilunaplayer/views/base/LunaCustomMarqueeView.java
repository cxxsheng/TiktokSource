package com.ss.android.ugc.aweme.minilunaplayer.views.base;

import X.C0XNL;
import X.C1098904Bk;
import X.C1900440zRf;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LunaCustomMarqueeView extends View {
    public static final int n = C1098904Bk.LIZIZ(18);
    public String a;
    public TextPaint b;
    public boolean c;
    public float d;
    public final ValueAnimator e;
    public boolean f;
    public float g;
    public int h;
    public Paint i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11283m;

    public final String getText() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.e.cancel();
        this.f = false;
        this.c = false;
        super.onDetachedFromWindow();
    }

    public final void setMaxWidth(int i) {
        this.k = i;
        invalidate();
    }

    public final void setTextColor(int i) {
        TextPaint textPaint = this.b;
        if (textPaint != null) {
            textPaint.setColor(i);
        }
        invalidate();
    }

    public final void setTextSizeDp(int i) {
        TextPaint textPaint = this.b;
        if (textPaint != null) {
            textPaint.setTextSize(C1098904Bk.LIZIZ(i));
        }
        invalidate();
    }

    public final void setTypeface(int i) {
        Typeface DEFAULT;
        TextPaint textPaint = this.b;
        if (textPaint != null) {
            try {
                DEFAULT = ResourcesCompat.getFont(getContext(), i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.ba.lun16", "gfon", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            if (DEFAULT == null) {
                DEFAULT = Typeface.DEFAULT;
                Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            }
            textPaint.setTypeface(DEFAULT);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getX() <= this.l) {
            zOnTouchEvent = super.onTouchEvent(event);
        } else {
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.ba.lun16", "com_ss_android_ugc_aweme_minilunaplayer_views_base_LunaCustomMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setText(CharSequence content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (Intrinsics.areEqual(this.a, content)) {
            return;
        }
        setContentDescription(content);
        this.a = content.toString();
        this.e.cancel();
        int iMeasureText = 0;
        this.f = false;
        this.c = false;
        TextPaint textPaint = this.b;
        if (textPaint != null) {
            iMeasureText = (int) textPaint.measureText(this.a);
        }
        this.l = getPaddingLeft() + iMeasureText + getPaddingRight();
        this.f11283m = iMeasureText;
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.f) {
            if (getWidth() < this.l) {
                this.c = true;
                ValueAnimator valueAnimator = this.e;
                valueAnimator.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 362));
                valueAnimator.setDuration(this.a.length() * 400);
                valueAnimator.setInterpolator(new LinearInterpolator());
                valueAnimator.setRepeatCount(-1);
                valueAnimator.start();
                this.f = true;
            } else {
                this.e.cancel();
            }
        }
        if (this.c) {
            canvas.clipRect(getPaddingLeft(), 0, getWidth() - getPaddingRight(), getHeight());
            float paddingLeft = getPaddingLeft();
            float height = (getHeight() + this.g) / 2.0f;
            canvas.save();
            canvas.translate((-this.d) * (this.f11283m + 100), 0.0f);
            String str = this.a;
            TextPaint textPaint = this.b;
            Intrinsics.checkNotNull(textPaint);
            canvas.drawText(str, paddingLeft, height, textPaint);
            TextPaint textPaint2 = this.b;
            Intrinsics.checkNotNull(textPaint2);
            canvas.drawText(this.a, paddingLeft + this.f11283m + 100, height, textPaint2);
            canvas.restore();
            Paint paint = this.i;
            if (paint != null) {
                canvas.drawRect((getWidth() - this.h) - getPaddingRight(), 0.0f, getWidth() - getPaddingRight(), getHeight(), paint);
                return;
            }
            return;
        }
        this.e.cancel();
        float paddingLeft2 = getPaddingLeft();
        float height2 = (getHeight() + this.g) / 2.0f;
        String str2 = this.a;
        TextPaint textPaint3 = this.b;
        Intrinsics.checkNotNull(textPaint3);
        canvas.drawText(str2, paddingLeft2, height2, textPaint3);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float fMeasureText;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        TextPaint textPaint = this.b;
        if (textPaint != null) {
            fMeasureText = textPaint.measureText(this.a);
        } else {
            fMeasureText = 0.0f;
        }
        if (this.k != -1 && fMeasureText > C1098904Bk.LIZIZ(r1)) {
            setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(C1098904Bk.LIZIZ(this.k + 2), Integer.MIN_VALUE), i2);
            return;
        }
        if (mode != 1073741824) {
            size = Math.min(this.l, size);
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LunaCustomMarqueeView(Context context, AttributeSet attributeSet) {
        Paint.FontMetrics fontMetrics;
        float f;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        getLayerType();
        this.a = "";
        this.e = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040d81, R.attr.__res_0x7f040da4});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, n);
        int color = typedArrayObtainStyledAttributes.getColor(0, C1900440zRf.LIZ(R.color.white, null));
        typedArrayObtainStyledAttributes.recycle();
        TextPaint textPaint = new TextPaint();
        this.b = textPaint;
        this.j = color;
        textPaint.setColor(color);
        TextPaint textPaint2 = this.b;
        if (textPaint2 != null) {
            textPaint2.setAntiAlias(true);
        }
        TextPaint textPaint3 = this.b;
        if (textPaint3 != null) {
            textPaint3.setFakeBoldText(true);
        }
        TextPaint textPaint4 = this.b;
        if (textPaint4 != null) {
            textPaint4.setTextSize(dimensionPixelSize);
        }
        TextPaint textPaint5 = this.b;
        if (textPaint5 != null) {
            textPaint5.setLetterSpacing(0.05f);
        }
        TextPaint textPaint6 = this.b;
        if (textPaint6 != null) {
            fontMetrics = textPaint6.getFontMetrics();
        } else {
            fontMetrics = null;
        }
        float f2 = 0.0f;
        if (fontMetrics != null) {
            f = fontMetrics.descent;
            f2 = fontMetrics.ascent;
        } else {
            f = 0.0f;
        }
        this.g = -(f + f2);
        this.h = C1098904Bk.LIZ(28.0f);
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.i = paint;
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Paint paint = this.i;
        if (paint != null) {
            paint.setShader(new LinearGradient((getWidth() - this.h) - getPaddingRight(), 0.0f, getWidth() - getPaddingRight(), 0.0f, new int[]{0, this.j}, (float[]) null, Shader.TileMode.REPEAT));
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.cancel();
        this.f = false;
        this.c = false;
    }
}
