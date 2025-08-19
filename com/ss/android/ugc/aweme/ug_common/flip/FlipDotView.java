package com.ss.android.ugc.aweme.ug_common.flip;

import X.C0XNL;
import X.C10882047h;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class FlipDotView extends View {
    public final Paint a;
    public String b;
    public final String c;
    public int d;
    public final Rect e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlipDotView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setPrefix(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!Intrinsics.areEqual(this.b, text)) {
            this.b = text;
            this.d = (int) this.a.measureText(text);
            requestLayout();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug_.flip.FlipDotView", "com_ss_android_ugc_aweme_ug_common_flip_FlipDotView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextAttr(C10882047h attr) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        Integer num = attr.LIZ;
        if (num != null && attr.LIZIZ != null && attr.LIZJ != null) {
            this.a.setColor(num.intValue());
            Float f = attr.LIZIZ;
            if (f != null) {
                this.a.setTextSize(f.floatValue());
            }
            Typeface typeface = attr.LIZJ;
            if (typeface != null) {
                this.a.setTypeface(typeface);
            }
            this.d = (int) this.a.measureText(this.b);
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
        canvas.drawText(strRelease, (getWidth() / 2.0f) - (this.d / 2), ((-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f) + (getHeight() / 2.0f), this.a);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        this.a.getTextBounds(strRelease, 0, strRelease.length(), this.e);
        int iMeasureText = ((int) this.a.measureText(strRelease)) - this.d;
        int iHeight = this.e.height();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            size = RangesKt___RangesKt.coerceAtMost(size, iMeasureText);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != 1073741824) {
            size2 = RangesKt___RangesKt.coerceAtMost(size2, iHeight);
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FlipDotView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0, 0);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(50.0f);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setAntiAlias(true);
        paint.setColor(-1);
        this.a = paint;
        this.b = "0";
        this.c = ".";
        this.e = new Rect();
        this.d = (int) paint.measureText(this.b);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
