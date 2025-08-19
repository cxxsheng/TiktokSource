package com.ss.android.ugc.aweme.feed.quick.helper;

import X.C1225360hsp;
import X.InterfaceC819010Vxo;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class SearchBadgeReplaceSpan extends ReplacementSpan implements InterfaceC819010Vxo {
    public final Drawable a;
    public final int b;
    public C1225360hsp c;
    public String d;
    public Function1<? super TextPaint, Unit> e;
    public int f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public int g;
    public final Drawable h;
    public boolean i;
    public float j;
    public final Lazy k;
    public TextPaint l;

    /* renamed from: m, reason: collision with root package name */
    public Path f10012m;

    @Override // X.InterfaceC819010Vxo
    public void onTouchEvent(View widget, MotionEvent event, TextExtraStruct textExtraStruct) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return;
            }
            this.i = false;
            return;
        }
        this.i = true;
    }

    public SearchBadgeReplaceSpan(Drawable drawable, int i, C1225360hsp c1225360hsp) {
        Drawable drawableMutate;
        this.a = drawable;
        this.b = i;
        this.c = c1225360hsp;
        if (drawable != null) {
            drawableMutate = drawable.mutate();
        } else {
            drawableMutate = null;
        }
        this.h = drawableMutate;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 284));
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Rect rect;
        float fMeasureText;
        Intrinsics.checkNotNullParameter(paint, "paint");
        Drawable drawable = this.h;
        if (drawable == null || (rect = drawable.getBounds()) == null) {
            rect = new Rect(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
        if (TextUtils.isEmpty(charSequence)) {
            fMeasureText = 0.0f;
        } else {
            fMeasureText = paint.measureText(charSequence, i, i2);
        }
        this.j = fMeasureText;
        return MathKt__MathJVMKt.roundToInt(fMeasureText) + (rect.right - rect.left) + this.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    @Override // android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r16, java.lang.CharSequence r17, int r18, int r19, float r20, int r21, int r22, int r23, android.graphics.Paint r24) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.helper.SearchBadgeReplaceSpan.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
    }
}
