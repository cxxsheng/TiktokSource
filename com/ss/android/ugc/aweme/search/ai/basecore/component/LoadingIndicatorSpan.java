package com.ss.android.ugc.aweme.search.ai.basecore.component;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class LoadingIndicatorSpan extends DynamicDrawableSpan {
    public final Context a;
    public final View b;
    public final float c;
    public boolean d;
    public final Lazy e;

    @Override // android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        return (Drawable) this.e.getValue();
    }

    public final void LIZ() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View view = this.b;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, viewGroup.getChildCount() - 1);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof FrameLayout) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, 0)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.invalidate();
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        this.b.invalidate();
    }

    public LoadingIndicatorSpan(Context context, View anchorView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = context;
        this.b = anchorView;
        this.c = 0.81f;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 652));
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (!this.d) {
            return;
        }
        Drawable drawable = getDrawable();
        float f2 = paint.getFontMetrics().bottom - paint.getFontMetrics().top;
        float f3 = this.c * f2;
        float fMeasureText = f + ((paint.measureText(charSequence, i, i2) - f3) / 2);
        canvas.save();
        canvas.translate(fMeasureText, i5 - f2);
        canvas.scale(f3 / drawable.getIntrinsicWidth(), f3 / drawable.getIntrinsicHeight());
        drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(f3), MathKt__MathJVMKt.roundToInt(f3));
        drawable.draw(canvas);
        canvas.restore();
    }
}
