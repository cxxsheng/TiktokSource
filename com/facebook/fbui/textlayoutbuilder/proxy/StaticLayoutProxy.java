package com.facebook.fbui.textlayoutbuilder.proxy;

import X.C1CA7;
import X.C1CN8;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes43.dex */
public class StaticLayoutProxy {
    public static TextDirectionHeuristic fromTextDirectionHeuristicCompat(C1CA7 c1ca7) {
        if (c1ca7 == C1CN8.LIZ) {
            return TextDirectionHeuristics.LTR;
        }
        if (c1ca7 == C1CN8.LIZIZ) {
            return TextDirectionHeuristics.RTL;
        }
        if (c1ca7 == C1CN8.LIZJ) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (c1ca7 == C1CN8.LIZLLL) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (c1ca7 == C1CN8.LJ) {
            return TextDirectionHeuristics.ANYRTL_LTR;
        }
        if (c1ca7 == C1CN8.LJFF) {
            return TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.FIRSTSTRONG_LTR;
    }

    public static StaticLayout create(CharSequence charSequence, int i, int i2, TextPaint textPaint, int i3, Layout.Alignment alignment, float f, float f2, boolean z, TextUtils.TruncateAt truncateAt, int i4, int i5, C1CA7 c1ca7) {
        try {
            return new StaticLayout(charSequence, i, i2, textPaint, i3, alignment, fromTextDirectionHeuristicCompat(c1ca7), f, f2, z, truncateAt, i4, i5);
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("utext_close")) {
                return new StaticLayout(charSequence, i, i2, textPaint, i3, alignment, fromTextDirectionHeuristicCompat(c1ca7), f, f2, z, truncateAt, i4, i5);
            }
            throw e;
        }
    }
}
