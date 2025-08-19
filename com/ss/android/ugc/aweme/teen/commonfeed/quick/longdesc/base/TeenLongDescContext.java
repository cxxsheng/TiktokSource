package com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.base;

import X.C1313070kAI;
import X.C1313090kAK;
import X.C1313160kAR;
import android.content.Context;
import android.os.Build;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenScrollMentionTextView;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenLongDescVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class TeenLongDescContext {
    public C1313090kAK LIZ;
    public C1313070kAI LIZIZ;
    public Context LIZJ;
    public String LIZLLL;
    public TeenLongDescVM LJ;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 745));

    public final C1313070kAI LIZIZ() {
        C1313070kAI c1313070kAI = this.LIZIZ;
        if (c1313070kAI != null) {
            return c1313070kAI;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    public final C1313090kAK LIZJ() {
        C1313090kAK c1313090kAK = this.LIZ;
        if (c1313090kAK != null) {
            return c1313090kAK;
        }
        Intrinsics.throwUninitializedPropertyAccessException("views");
        return null;
    }

    public final void LIZLLL(CharSequence charSequence) {
        C1313070kAI c1313070kAILIZIZ = LIZIZ();
        SpannableStringBuilder spannableStringBuilderLIZ = C1313160kAR.LIZ(charSequence);
        c1313070kAILIZIZ.getClass();
        Intrinsics.checkNotNullParameter(spannableStringBuilderLIZ, "<set-?>");
        c1313070kAILIZIZ.LIZLLL = spannableStringBuilderLIZ;
    }

    public static Layout LIZ(TeenScrollMentionTextView descView, CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        Intrinsics.checkNotNullParameter(descView, "descView");
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        int measuredWidth = descView.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = MathKt__MathJVMKt.roundToInt(ScreenUtils.getScreenWidth2(descView.getContext()) * 0.8d);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            DynamicLayout.Builder includePad = DynamicLayout.Builder.obtain(charSequence2, descView.getPaint(), measuredWidth).setBreakStrategy(descView.getBreakStrategy()).setLineSpacing(descView.getLineSpacingExtra(), descView.getLineSpacingMultiplier()).setIncludePad(descView.getIncludeFontPadding());
            Intrinsics.checkNotNullExpressionValue(includePad, "setIncludePad(...)");
            includePad.setUseLineSpacingFromFallbacks(true);
            includePad.setJustificationMode(descView.getJustificationMode());
            DynamicLayout dynamicLayoutBuild = includePad.build();
            Intrinsics.checkNotNull(dynamicLayoutBuild);
            return dynamicLayoutBuild;
        }
        return new DynamicLayout(charSequence2, descView.getPaint(), descView.getWidth(), Layout.Alignment.ALIGN_NORMAL, descView.getLineSpacingExtra(), descView.getLineSpacingMultiplier(), descView.getIncludeFontPadding());
    }
}
