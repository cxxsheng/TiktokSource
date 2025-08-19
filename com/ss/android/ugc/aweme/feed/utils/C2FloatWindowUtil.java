package com.ss.android.ugc.aweme.feed.utils;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class C2FloatWindowUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(424));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(425));

    public static void LIZ(View... views) {
        int i;
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    int i2 = layoutParams.width;
                    if (i2 > 0 && (i = layoutParams.height) > 0) {
                        layoutParams.width = (int) (i2 * 0.24f);
                        layoutParams.height = (int) (i * 0.24f);
                    }
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (Integer.valueOf(marginLayoutParams.topMargin).intValue() != 0) {
                            marginLayoutParams.topMargin = (int) (r1.intValue() * 0.24f);
                        }
                        if (Integer.valueOf(marginLayoutParams.bottomMargin).intValue() != 0) {
                            marginLayoutParams.bottomMargin = (int) (r1.intValue() * 0.24f);
                        }
                        if (Integer.valueOf(marginLayoutParams.leftMargin).intValue() != 0) {
                            marginLayoutParams.leftMargin = (int) (r1.intValue() * 0.24f);
                        }
                        if (Integer.valueOf(marginLayoutParams.rightMargin).intValue() != 0) {
                            marginLayoutParams.rightMargin = (int) (r1.intValue() * 0.24f);
                        }
                    }
                }
                Float fValueOf = Float.valueOf(view.getTranslationX());
                if (fValueOf.floatValue() != 0.0f) {
                    view.setTranslationX(fValueOf.floatValue() * 0.24f);
                }
                Float fValueOf2 = Float.valueOf(view.getTranslationY());
                if (fValueOf2.floatValue() != 0.0f) {
                    view.setTranslationY(fValueOf2.floatValue() * 0.24f);
                }
                if (view.getClipBounds() != null && !view.getClipBounds().isEmpty()) {
                    view.setClipBounds(null);
                }
                if (view.getHeight() > view.getWidth() && view.getTranslationY() != 0.0f) {
                    view.setTranslationY(0.0f);
                }
                view.requestLayout();
            }
        }
    }
}
