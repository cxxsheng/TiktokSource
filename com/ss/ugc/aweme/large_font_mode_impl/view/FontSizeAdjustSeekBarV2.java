package com.ss.ugc.aweme.large_font_mode_impl.view;

import X.C0XNL;
import X.C375401Rd;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.view.FontSizeAdjustSeekBarV2;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FontSizeAdjustSeekBarV2 extends AppCompatSeekBar {
    public final float a;
    public final TextPaint b;
    public final List<C375401Rd> c;
    public Function1<? super FontMode, Unit> d;
    public int e;
    public float f;
    public float g;
    public final RectF h;

    public final void setOnProgressChangeListener(Function1<? super FontMode, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.d = action;
    }

    public static float LIZIZ(Number number) {
        return UnitUtils.dp2px(number.doubleValue());
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.u.aw.lar.v.FontSizeAdjustSeekBarV2", "com_ss_ugc_aweme_large_font_mode_impl_view_FontSizeAdjustSeekBarV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int size = ((ArrayList) this.c).size();
        int progress = getProgress();
        int i = 0;
        if (progress < 0 || progress >= size) {
            setProgress(0);
        }
        float width = (((getWidth() - getPaddingLeft()) - getPaddingRight()) - ((getMax() + 1) * this.f)) / getMax();
        this.b.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060c37));
        this.b.setStyle(Paint.Style.FILL);
        this.h.offsetTo(getPaddingLeft() + (this.f * getProgress()) + (getProgress() * width), getPaddingTop());
        RectF rectF = this.h;
        float f = this.g;
        canvas.drawRoundRect(rectF, f, f, this.b);
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            float paddingLeft = getPaddingLeft();
            float f2 = this.f;
            float f3 = i;
            float f4 = 2;
            float f5 = paddingLeft + (f2 * f3) + (f3 * width) + (f2 / f4);
            if (i == getProgress()) {
                this.b.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
                TextPaint textPaint = this.b;
                next.getClass();
                textPaint.setTextSize(LIZIZ(Float.valueOf(0.0f)));
            } else {
                this.b.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                this.b.setTextSize(this.a);
            }
            Paint.FontMetrics fontMetrics = this.b.getFontMetrics();
            float height = ((getHeight() / 2) - (fontMetrics.ascent / f4)) - (fontMetrics.descent / f4);
            next.getClass();
            canvas.drawText(null, f5, height, this.b);
            i = i2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontSizeAdjustSeekBarV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontSizeAdjustSeekBarV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LIZIZ(15);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.c = new ArrayList();
        this.h = new RectF();
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.defaultFromStyle(1));
        setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0Wcx
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                FontSizeAdjustSeekBarV2 fontSizeAdjustSeekBarV2;
                Function1<? super FontMode, Unit> function1;
                if (z && i2 >= 0 && i2 < this.a.c.size() && (function1 = (fontSizeAdjustSeekBarV2 = this.a).d) != null) {
                    ((ArrayList) fontSizeAdjustSeekBarV2.c).get(i2).getClass();
                    function1.invoke(null);
                }
            }
        });
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.e != getWidth()) {
            if (getWidth() != 0 && ((ArrayList) this.c).size() != 0) {
                this.f = ((getWidth() - LIZIZ(10)) - (LIZIZ(12) * (((ArrayList) this.c).size() - 1))) / ((ArrayList) this.c).size();
                this.g = LIZIZ(8);
                this.h.set(0.0f, 0.0f, this.f, LIZIZ(35));
            }
            this.e = getWidth();
        }
    }
}
