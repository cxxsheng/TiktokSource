package com.ss.android.ugc.aweme.filter.widget;

import X.C0XNL;
import X.InterfaceC831610Wd2;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.FontType;
import com.ss.android.ugc.tools.view.style.StyleCentre;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class FilterBeautySeekBar extends AppCompatSeekBar {
    public final float a;
    public String b;
    public final Paint c;
    public float d;
    public float e;
    public float f;
    public final float g;
    public final float h;
    public final float i;
    public final boolean j;
    public int k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f10209m;
    public boolean n;
    public boolean o;

    @Override // android.widget.ProgressBar
    public synchronized int getProgress() {
        int progress;
        progress = super.getProgress();
        String strValueOf = String.valueOf(progress);
        this.b = strValueOf;
        if (!"0".equals(strValueOf) && this.n) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append("%");
            this.b = StringBuilderCache.release(sb);
        }
        Paint paint = this.c;
        if (paint != null) {
            this.d = paint.measureText(this.b);
        }
        return progress;
    }

    public void setDisplayPercent(boolean z) {
        this.n = z;
    }

    public void setShowText(boolean z) {
        this.o = z;
    }

    public void setDefaultDotProgress(int i) {
        this.k = i;
        invalidate();
    }

    public void setTextColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public void setTextSize(float f) {
        Paint paint = this.c;
        if (paint != null) {
            paint.setTextSize(f);
            invalidate();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.w.FilterBeautySeekBar", "com_ss_android_ugc_aweme_filter_widget_FilterBeautySeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect bounds = getProgressDrawable().getBounds();
        float progress = getProgress() / getMax();
        float f = this.k / 100.0f;
        if (UIUtils.isRTL(this)) {
            progress = 1.0f - progress;
            f = 1.0f - f;
        }
        if (this.o) {
            float fWidth = ((bounds.width() * progress) - (this.d / 2.0f)) + this.e;
            float f2 = this.i;
            this.c.setFakeBoldText(true);
            canvas.drawText(this.b, fWidth, f2, this.c);
        }
        if (this.k != -1 && this.j) {
            canvas.drawCircle((bounds.width() * f) + this.e, ((getHeight() + this.g) - this.h) / 2.0f, LIZIZ(getContext(), this.l), this.f10209m);
        }
    }

    public FilterBeautySeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarStyle);
    }

    public static float LIZIZ(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public FilterBeautySeekBar(Context context, AttributeSet attributeSet, int i) {
        Typeface font;
        super(context, attributeSet, i);
        this.b = "";
        this.i = LIZIZ(getContext(), 10.0f);
        this.o = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f0402b1, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404c3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404c4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404c5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040825, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa0, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa2, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa4, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b06, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c3a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d96, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e0c}, i, 0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        int color = 0;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 5) {
                color = typedArrayObtainStyledAttributes.getColor(index, -1);
            } else if (index == 7) {
                this.a = typedArrayObtainStyledAttributes.getDimension(index, 15.0f);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            this.e = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        } else {
            this.e = LIZIZ(context, 10.0f);
        }
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.f = typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
        } else {
            this.f = this.e;
        }
        if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.g = typedArrayObtainStyledAttributes.getDimension(11, 0.0f);
        } else {
            this.g = LIZIZ(context, 13.0f);
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.h = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        } else {
            this.h = this.g;
        }
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            this.i = typedArrayObtainStyledAttributes.getDimension(10, 10.0f);
        }
        this.j = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.k = typedArrayObtainStyledAttributes.getInt(2, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, -1);
        this.l = typedArrayObtainStyledAttributes.getFloat(3, 2.5f);
        String string = typedArrayObtainStyledAttributes.getString(6);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        paint.setColor(color);
        if (!TextUtils.isEmpty(string)) {
            Typeface typefaceLIZ = StyleCentre.LIZ(string);
            paint.setTypeface(typefaceLIZ == null ? Typeface.defaultFromStyle(1) : typefaceLIZ);
        } else {
            FontType fontType = FontType.MEDIUM;
            StyleCentre styleCentre = StyleCentre.LIZ;
            Intrinsics.checkNotNullParameter(fontType, "fontType");
            StyleCentre styleCentre2 = StyleCentre.LIZ;
            styleCentre2.getClass();
            InterfaceC831610Wd2 interfaceC831610Wd2 = (InterfaceC831610Wd2) StyleCentre.LIZJ.getValue(styleCentre2, StyleCentre.LIZIZ[0]);
            if (interfaceC831610Wd2 != null && (font = interfaceC831610Wd2.getFont(fontType.getVALUE())) != null) {
                paint.setTypeface(font);
            }
        }
        paint.setTextSize(this.a);
        Rect rect = new Rect();
        String strValueOf = String.valueOf(getProgress());
        this.b = strValueOf;
        paint.getTextBounds(strValueOf, 0, strValueOf.length(), rect);
        Paint paint2 = new Paint();
        this.f10209m = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(color2);
        setPadding((int) this.e, (int) this.g, (int) this.f, (int) this.h);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Wd1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (UIUtils.isRTL(this.a)) {
                    FilterBeautySeekBar filterBeautySeekBar = this.a;
                    float f = filterBeautySeekBar.e;
                    float f2 = filterBeautySeekBar.f;
                    filterBeautySeekBar.e = f2;
                    filterBeautySeekBar.f = f;
                    filterBeautySeekBar.setPadding((int) f2, (int) filterBeautySeekBar.g, (int) f, (int) filterBeautySeekBar.h);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
            }
        });
    }
}
