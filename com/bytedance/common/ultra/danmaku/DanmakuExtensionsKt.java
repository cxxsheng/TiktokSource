package com.bytedance.common.ultra.danmaku;

import android.graphics.Paint;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class DanmakuExtensionsKt {
    public static final int getAlpha(int i) {
        return (i >> 24) & 255;
    }

    public static final float allHeight(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return fontMetrics.bottom - fontMetrics.top;
    }

    public static final float baseLine(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        return -paint.getFontMetrics().ascent;
    }

    public static final int baseLineInt(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        return -paint.getFontMetricsInt().ascent;
    }

    public static final float height(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return fontMetrics.bottom - fontMetrics.ascent;
    }

    public static final int heightInt(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        return fontMetricsInt.bottom - fontMetricsInt.ascent;
    }

    public static final /* synthetic */ <T extends Number> int getDp(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, t2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static final /* synthetic */ <T extends Number> float getDpFloat(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return TypedValue.applyDimension(1, t2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final float height(Paint paint, float f) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        paint.setTextSize(f);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return fontMetrics.bottom - fontMetrics.ascent;
    }

    public static final <E> boolean compatRemoveIf(Collection<E> collection, Function1<? super E, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<E> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static final <E> E findAndRemove(Collection<E> collection, Function1<? super E, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            E next = it.next();
            if (predicate.invoke(next).booleanValue()) {
                it.remove();
                return next;
            }
        }
        return null;
    }
}
