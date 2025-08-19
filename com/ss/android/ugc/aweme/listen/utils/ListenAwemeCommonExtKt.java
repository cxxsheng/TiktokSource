package com.ss.android.ugc.aweme.listen.utils;

import X.C1044620dBJ;
import X.C1501905na;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeLargeFontExperiment;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public final class ListenAwemeCommonExtKt {
    public static final float LIZ = FontMode.LargeFont115.getFontScale();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(642));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(423));

    public static final boolean LIZIZ() {
        return ListenAwemeLargeFontExperiment.LIZ();
    }

    public static final float LIZJ() {
        FontMode fontMode;
        FontMode fontMode2;
        float fontScale = 1.0f;
        if (!ListenAwemeLargeFontExperiment.LIZ()) {
            return 1.0f;
        }
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
            if (iLargeFontModeServiceLIZ != null && (fontMode2 = iLargeFontModeServiceLIZ.getFontMode()) != null) {
                fontScale = fontMode2.getFontScale();
            }
            return RangesKt___RangesKt.coerceAtMost(fontScale, FontMode.LargeFont115.getFontScale());
        }
        ILargeFontModeService iLargeFontModeServiceLIZ2 = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ2 == null || (fontMode = iLargeFontModeServiceLIZ2.getFontMode()) == null) {
            return 1.0f;
        }
        return fontMode.getFontScale();
    }

    public static final int LIZLLL(int i) {
        if (!LIZIZ()) {
            return i;
        }
        return MathKt__MathJVMKt.roundToInt(i * LIZJ());
    }

    public static final void LIZ(View view) {
        if (ListenAwemeLargeFontExperiment.LIZ() && view != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4b);
            if (textView != null) {
                LJI(textView, null, null);
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n3z);
            if (appCompatTextView != null) {
                appCompatTextView.setTextSize(1, 15.0f);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n3z);
            if (textView2 != null) {
                LJI(textView2, null, null);
            }
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ch_);
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextSize(2, 10.0f);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4a);
            if (textView3 != null) {
                LJI(textView3, null, null);
            }
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4d);
            if (textView4 != null) {
                LJI(textView4, null, null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n5a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Float.valueOf(RangesKt___RangesKt.coerceAtMost(LIZJ(), LIZ)), null, null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4f);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Float.valueOf(RangesKt___RangesKt.coerceAtMost(LIZJ(), LIZ)), null, null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4x);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, Float.valueOf(RangesKt___RangesKt.coerceAtMost(LIZJ(), LIZ)), null, null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n42);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, null, null, null);
            }
            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n43);
            if (textView5 != null) {
                LJI(textView5, null, null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4__res_0x7f0a5e60);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, null, null, null);
            }
            TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4_);
            if (textView6 != null) {
                LJI(textView6, null, null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4o);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, null, null, null);
            }
            TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4p);
            if (textView7 != null) {
                LJI(textView7, null, null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4h);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, null, null, null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4g);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, null, null, null);
            }
            TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4i);
            if (textView8 != null) {
                LJI(textView8, null, null);
            }
        }
    }

    public static final void LJI(TextView textView, Float f, Float f2) {
        float textSize;
        float fLIZJ;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (f2 != null) {
            textSize = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            textSize = textView.getTextSize();
        }
        if (f != null) {
            fLIZJ = f.floatValue();
        } else {
            fLIZJ = LIZJ();
        }
        textView.setTextSize(0, textSize * fLIZJ);
    }

    public static final void LJIIIIZZ(View view, Integer num, Integer num2) {
        if (view == null) {
            return;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            C1044620dBJ.LJJJZ(view, C1501905na.LIZIZ(iIntValue));
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = C1501905na.LIZIZ(iIntValue);
            }
        }
        if (num2 != null) {
            C1044620dBJ.LJJJLL(view, C1501905na.LIZIZ(num2.intValue()));
        }
    }

    public static final void LJ(View view, Float f, Float f2, Float f3) {
        float fLIZJ;
        int iRoundToInt;
        boolean z;
        int iRoundToInt2;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getLayoutParams().width <= 0 && view.getLayoutParams().height <= 0) {
            return;
        }
        if (f != null) {
            fLIZJ = f.floatValue();
        } else {
            fLIZJ = LIZJ();
        }
        if (f2 != null) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = view.getLayoutParams().width;
        }
        Integer numValueOf = Integer.valueOf(iRoundToInt);
        if (numValueOf.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int iIntValue = numValueOf.intValue();
            view.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(RangesKt___RangesKt.coerceAtLeast(iIntValue, 0) * fLIZJ);
        }
        if (f3 != null) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt2 = view.getLayoutParams().height;
        }
        Integer numValueOf2 = Integer.valueOf(iRoundToInt2);
        if (numValueOf2.intValue() > 0) {
            int iIntValue2 = numValueOf2.intValue();
            view.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(RangesKt___RangesKt.coerceAtLeast(iIntValue2, 0) * fLIZJ);
        }
    }
}
