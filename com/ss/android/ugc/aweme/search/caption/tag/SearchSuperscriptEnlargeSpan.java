package com.ss.android.ugc.aweme.search.caption.tag;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.settings.SearchCommentMagnifierBugfixSetting;
import com.ss.android.ugc.aweme.text.TextSpanOpt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SearchSuperscriptEnlargeSpan extends ReplacementSpan {
    public final int a;
    public final Drawable b;
    public final Lazy c;
    public final Lazy d;
    public int e;

    public SearchSuperscriptEnlargeSpan(Context context, boolean z, int i) {
        Drawable drawable;
        float f;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        if (z) {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08557d);
        } else {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08557c);
        }
        if (drawable != null) {
            Resources resources = context.getResources();
            if (resources != null && (configuration = resources.getConfiguration()) != null) {
                f = configuration.fontScale;
            } else {
                f = 1.0f;
            }
            int iDp2px = UnitUtils.dp2px(f * 10.0f);
            drawable.setBounds(0, 0, iDp2px, iDp2px);
        } else {
            drawable = null;
        }
        this.b = drawable;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(549));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(548));
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int iMeasureText;
        Rect bounds;
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        int iWidth = 0;
        if (text.length() > 0) {
            iMeasureText = (int) paint.measureText(text, i, i2);
        } else {
            iMeasureText = 0;
        }
        Drawable drawable = this.b;
        if (drawable != null && (bounds = drawable.getBounds()) != null) {
            iWidth = bounds.width();
        }
        return iMeasureText + iWidth;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Paint paint2;
        int iMin;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (text.length() > 0) {
            canvas.save();
            if (TextSpanOpt.LIZ()) {
                paint2 = (Paint) this.c.getValue();
                paint2.set(paint);
            } else {
                paint2 = new Paint(paint);
            }
            paint2.setAntiAlias(true);
            paint2.setColor(this.a);
            canvas.drawText(text, i, i2, f, i4, paint2);
            if (this.b != null) {
                float fMeasureText = paint.measureText(text, i, i2) + f;
                Rect rect = new Rect();
                paint.getTextBounds(text.toString(), 0, i2, rect);
                if (((Boolean) SearchCommentMagnifierBugfixSetting.LIZ.getValue()).booleanValue()) {
                    if (this.e == 0) {
                        paint.getTextBounds("抖", 0, 1, (Rect) this.d.getValue());
                        this.e = ((Rect) this.d.getValue()).top;
                    }
                    iMin = Math.min(this.e, rect.top);
                } else {
                    iMin = rect.top;
                }
                canvas.translate(fMeasureText, iMin + i4);
                this.b.draw(canvas);
            }
            canvas.restore();
        }
    }
}
