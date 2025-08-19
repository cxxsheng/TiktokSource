package com.ss.android.ugc.aweme.aggregation.story.module.newstyle;

import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.aggregation.ui.IncompleteDiggAnimationView;
import com.ss.android.ugc.aweme.story.NewStoryNewStyleIconType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class FeedSocialDiggCommentModule {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(62));

    public static boolean LIZJ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static void LIZ(ImageView imageView) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        IncompleteDiggAnimationView incompleteDiggAnimationView;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (!LIZJ() && marginLayoutParams != null) {
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (NewStoryNewStyleIconType.LIZ() == 2 && (imageView instanceof IncompleteDiggAnimationView) && (incompleteDiggAnimationView = (IncompleteDiggAnimationView) imageView) != null) {
                incompleteDiggAnimationView.setUseColorAnim(true);
            }
            if (NewStoryNewStyleIconType.LIZ() == 2) {
                imageView.setScaleX(1.07f);
                imageView.setScaleY(1.07f);
            }
        }
    }

    public static void LIZIZ(DuxTextView duxTextView) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (duxTextView != null) {
            ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (!LIZJ() && marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            duxTextView.setShadowLayer(2.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A000000"));
            if (NewStoryNewStyleIconType.LIZ() != 0 && NewStoryNewStyleIconType.LIZ() != 2 && NewStoryNewStyleIconType.LIZ() != 3) {
                ViewExtensionsKt.makeGone(duxTextView);
            }
        }
    }
}
