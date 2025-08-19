package com.ss.ugc.aweme.large_font_mode_impl.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FontSizeAdjustSeekBar extends AppCompatSeekBar {
    public final TextPaint a;
    public final Rect b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public LinkedHashMap<FontMode, String> g;
    public List<FontMode> h;
    public List<String> i;

    private final float getMaxFontScale() {
        Set<FontMode> setKeySet = this.g.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        FontMode fontMode = (FontMode) CollectionsKt___CollectionsKt.maxOrNull((Iterable) setKeySet);
        if (fontMode != null) {
            return fontMode.getSpecialScale();
        }
        return 1.0f;
    }

    public final float LIZIZ(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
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
                CatcherTrace.reportThrowable(e, "c.s.u.aw.lar.v.FontSizeAdjustSeekBar", "com_ss_ugc_aweme_large_font_mode_impl_view_FontSizeAdjustSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(LinkedHashMap<FontMode, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.g = data;
        this.h = new ArrayList(data.keySet());
        this.i = new ArrayList(data.values());
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        setMax(this.g.size() - 1);
        int width = canvas.getWidth();
        int height = canvas.getHeight() / 2;
        Rect rect = this.b;
        rect.top = height;
        rect.left = getPaddingLeft();
        this.b.bottom = ((int) LIZIZ(1.0f)) + height;
        this.b.right = width - getPaddingRight();
        this.a.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060c33));
        canvas.drawRect(this.b, this.a);
        int paddingLeft = ((width - getPaddingLeft()) - getPaddingRight()) / getMax();
        int max = getMax();
        if (max >= 0) {
            int i = 0;
            while (true) {
                Rect rect2 = this.b;
                float f = 2;
                rect2.top = height - ((int) (this.d / f));
                int i2 = paddingLeft * i;
                rect2.left = (i2 - ((int) (this.e / f))) + getPaddingLeft();
                this.b.right = ((int) (this.e / f)) + i2 + getPaddingLeft();
                this.b.bottom = ((int) (this.d / f)) + height;
                this.a.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060c33));
                canvas.drawRect(this.b, this.a);
                String str = this.i.get(i);
                this.a.getTextBounds(str, 0, str.length(), this.b);
                this.a.setTextSize(LIZIZ(this.c * this.h.get(i).getSpecialScale()));
                this.a.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060c35));
                this.a.setXfermode(null);
                canvas.drawText(str, (i2 - (this.e / f)) + getPaddingLeft(), height + (this.d / f) + LIZIZ(this.c * getMaxFontScale()) + (this.f / f), this.a);
                if (i == max) {
                    break;
                } else {
                    i++;
                }
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontSizeAdjustSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.b = new Rect();
        this.c = 15.0f;
        this.d = LIZIZ(9.0f);
        this.e = LIZIZ(1.0f);
        this.f = LIZIZ(24.0f);
        LIZIZ(20.0f);
        this.g = new LinkedHashMap<>();
        this.h = new LinkedList(this.g.keySet());
        this.i = new LinkedList(this.g.values());
        textPaint.setTextSize(LIZIZ(15.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
    }
}
