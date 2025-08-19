package com.bytedance.ies.ugc.aweme.slides.minidetail.utils;

import X.C08MM;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.util.TypedValue;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.views.MentionTextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class AdTextDescribeUtil {
    public final String LIZ;
    public final MentionTextView LIZIZ;
    public final LinearLayout LIZJ;
    public int LIZLLL;
    public int LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public final int LIZ() {
        return ((Number) this.LJI.getValue()).intValue();
    }

    public final boolean LIZJ() {
        return ((Boolean) this.LJII.getValue()).booleanValue();
    }

    public final int LIZIZ(CharSequence charSequence) {
        TextPaint paint = this.LIZIZ.getPaint();
        int fixedScreenWidth = ScreenUtils.getFixedScreenWidth(this.LIZIZ.getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (fixedScreenWidth <= 0) {
            return 0;
        }
        DynamicLayout dynamicLayout = new DynamicLayout(charSequence, paint, fixedScreenWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        return (int) paint.measureText(String.valueOf(charSequence.subSequence(dynamicLayout.getLineStart(dynamicLayout.getLineCount() - 1), dynamicLayout.getLineEnd(dynamicLayout.getLineCount() - 1))));
    }

    public AdTextDescribeUtil(String desc, C08MM viewProvider) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        this.LIZ = desc;
        this.LIZIZ = viewProvider.LJIJJLI();
        this.LIZJ = viewProvider.LJIL();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 86));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 85));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 87));
    }
}
