package com.ss.android.ugc.aweme.widget;

import X.C1605970rmi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.style.ImageSpan;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CenterImageSpan extends ImageSpan {
    public int a;
    public int b;
    public int c;
    public int d;
    public WeakReference<Drawable> e;
    public float f;
    public final Align g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Align {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Align[] $VALUES;
        public static final Align BASELINE;
        public static final Align BOTTOM;
        public static final Align CENTER;

        public static EnumEntries<Align> getEntries() {
            return $ENTRIES;
        }

        public static Align[] values() {
            return (Align[]) $VALUES.clone();
        }

        static {
            Align align = new Align("BASELINE", 0);
            BASELINE = align;
            Align align2 = new Align("CENTER", 1);
            CENTER = align2;
            Align align3 = new Align("BOTTOM", 2);
            BOTTOM = align3;
            Align[] alignArr = {align, align2, align3};
            $VALUES = alignArr;
            $ENTRIES = EnumEntriesKt.enumEntries(alignArr);
        }

        public static Align valueOf(String str) {
            return (Align) Enum.valueOf(Align.class, str);
        }

        public Align(String str, int i) {
        }
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        Drawable drawable;
        WeakReference<Drawable> weakReference = this.e;
        if (weakReference == null || (drawable = weakReference.get()) == null) {
            drawable = super.getDrawable();
            if (drawable != null) {
                double intrinsicWidth = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
                int intrinsicWidth2 = this.a;
                if (intrinsicWidth2 <= 0) {
                    intrinsicWidth2 = drawable.getIntrinsicWidth();
                }
                this.a = intrinsicWidth2;
                int intrinsicHeight = this.b;
                if (intrinsicHeight <= 0) {
                    intrinsicHeight = drawable.getIntrinsicHeight();
                }
                this.b = intrinsicHeight;
                if (drawable.getIntrinsicWidth() > drawable.getIntrinsicHeight()) {
                    this.b = (int) (this.a / intrinsicWidth);
                } else if (drawable.getIntrinsicWidth() < drawable.getIntrinsicHeight()) {
                    this.a = (int) (this.b * intrinsicWidth);
                }
                drawable.setBounds(0, 0, this.a, this.b);
                this.e = new WeakReference<>(drawable);
            } else {
                return null;
            }
        }
        return drawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterImageSpan(Drawable drawable) {
        super(drawable);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.g = Align.CENTER;
        new Rect();
    }

    public final void LIZ(int i, int i2) {
        this.c = i;
        this.d = i2;
        WeakReference<Drawable> weakReference = this.e;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterImageSpan(Context context, Uri uri) {
        super(context, uri);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.g = Align.CENTER;
        new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterImageSpan(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = Align.CENTER;
        new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterImageSpan(Context context, Bitmap bitmap) {
        super(context, bitmap);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.g = Align.CENTER;
        new Rect();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return 0;
        }
        Rect bounds = drawable.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i3 = fontMetricsInt2.descent - fontMetricsInt2.ascent;
            int iHeight = bounds.height();
            int i4 = C1605970rmi.LIZ[this.g.ordinal()];
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 == 3) {
                        fontMetricsInt.ascent = (-bounds.bottom) + fontMetricsInt.descent;
                        fontMetricsInt.descent = 0;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    fontMetricsInt.ascent = -bounds.bottom;
                    fontMetricsInt.descent = 0;
                }
            } else {
                float f = iHeight - i3;
                int i5 = fontMetricsInt2.ascent - ((int) (f / 2.0f));
                fontMetricsInt.ascent = i5;
                this.f = 0.0f + (f % 2.0f);
                fontMetricsInt.descent = i5 + iHeight;
            }
            fontMetricsInt.top = fontMetricsInt.ascent;
            fontMetricsInt.bottom = fontMetricsInt.descent;
        }
        return bounds.right + this.c + this.d;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        canvas.save();
        Rect bounds = drawable.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        int i6 = i5 - bounds.bottom;
        Align align = this.g;
        if (align == Align.BASELINE) {
            i6 -= paint.getFontMetricsInt().descent;
            this.f = 0.0f;
        } else if (align == Align.CENTER) {
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            Intrinsics.checkNotNullExpressionValue(fontMetricsInt, "getFontMetricsInt(...)");
            i6 = ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) - bounds.bottom) / 2;
            this.f += r2 % 2;
        }
        canvas.translate(f + this.c, i6 - (this.f / 2.0f));
        try {
            drawable.draw(canvas);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.w.CenterImageSpan", "dra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        canvas.restore();
    }
}
