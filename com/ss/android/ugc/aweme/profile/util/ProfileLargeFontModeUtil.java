package com.ss.android.ugc.aweme.profile.util;

import X.C0XZE;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.experiment.ProfileMusicTabLargeFontModeExp;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public final class ProfileLargeFontModeUtil implements C0XZE {
    public static final ProfileLargeFontModeUtil LIZ = new ProfileLargeFontModeUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(790));

    public static float LJIJI() {
        return LargeFontModeService.LIZ().getFontMode().getFontScale();
    }

    public static float LJIILJJIL() {
        if (((Number) ProfileMusicTabLargeFontModeExp.LIZ.getValue()).intValue() == 1) {
            return LJIJJ();
        }
        return 1.0f;
    }

    public static boolean LJIL() {
        if (LJIJI() > FontMode.StandardFont100.getFontScale()) {
            return true;
        }
        return false;
    }

    public static float LJIJ() {
        boolean z;
        float fontScale = FontMode.StandardFont100.getFontScale();
        float fontScale2 = FontMode.LargeFont130.getFontScale();
        float fLJIJJ = LJIJJ();
        if (fontScale <= fLJIJJ && fLJIJJ <= fontScale2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return TypedValue.applyDimension(1, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * LJIJJ();
        }
        return TypedValue.applyDimension(1, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static float LJIJJ() {
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            return RangesKt___RangesKt.coerceAtMost(LJIJI(), FontMode.LargeFont115.getFontScale());
        }
        return LJIJI();
    }

    public static int LJIILLIIL() {
        boolean z;
        float fontScale = FontMode.StandardFont100.getFontScale();
        float fontScale2 = FontMode.LargeFont130.getFontScale();
        float fLJIJJ = LJIJJ();
        if (fontScale <= fLJIJJ && fLJIJJ <= fontScale2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * LJIJJ());
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.C0XZE
    public final int LJ(int i) {
        return LJIIZILJ(i);
    }

    @Override // X.C0XZE
    public final int LJFF(int i) {
        return LJIIJJI(i);
    }

    @Override // X.C0XZE
    public final int LJIIIIZZ(int i) {
        return LJIJJLI(i);
    }

    public static int LJIIL(int i) {
        LIZ.getClass();
        return LJIIZILJ(i);
    }

    public static int LJIILIIL(int i) {
        LIZ.getClass();
        return LJIIZILJ(i);
    }

    public static int LJIJJLI(int i) {
        LIZ.getClass();
        return LJIIZILJ(i);
    }

    @Override // X.C0XZE
    public final void LIZJ(View view) {
        if (view != null) {
            LJJ(LJIILJJIL(), view);
        }
    }

    @Override // X.C0XZE
    public final void LJII(View view) {
        if (view != null) {
            view.setPadding((int) (view.getPaddingLeft() * LJIILJJIL()), (int) (view.getPaddingTop() * LJIILJJIL()), (int) (view.getPaddingRight() * LJIILJJIL()), (int) (view.getPaddingBottom() * LJIILJJIL()));
        }
    }

    public static int LJIIJJI(int i) {
        float fontScale = FontMode.StandardFont100.getFontScale();
        float fontScale2 = FontMode.LargeFont130.getFontScale();
        float fLJIJI = LJIJI();
        if (fontScale <= fLJIJI && fLJIJI <= fontScale2) {
            if (ProfileLargeFontRefineExp.LIZ()) {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, MathKt__MathJVMKt.roundToInt(i * LJIJI()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * LJIJI());
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static int LJIILL(int i) {
        float fLJIJI = LJIJI();
        FontMode fontMode = FontMode.LargeFont115;
        if (fLJIJI > fontMode.getFontScale()) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * fontMode.getFontScale());
        }
        if (LJIJI() >= FontMode.StandardFont100.getFontScale()) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * LJIJI());
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static int LJIIZILJ(int i) {
        float fontScale = FontMode.StandardFont100.getFontScale();
        float fontScale2 = FontMode.LargeFont130.getFontScale();
        float fLJIJJ = LJIJJ();
        if (fontScale <= fLJIJJ && fLJIJJ <= fontScale2) {
            if (ProfileLargeFontRefineExp.LIZ()) {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, MathKt__MathJVMKt.roundToInt(i * LJIJJ()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * LJIJJ());
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.C0XZE
    public final void LIZLLL(int i, View view) {
        if (view != null) {
            LIZ.getClass();
            LayoutParamExtensionsKt.setLayoutWidth(view, LJIIZILJ(i));
            LayoutParamExtensionsKt.LIZLLL(view, LJIIZILJ(i));
        }
    }

    public static void LJJ(float f, View view) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            int i2 = layoutParams.width;
            if (i2 >= 0 && (i = layoutParams.height) >= 0) {
                layoutParams.width = (int) (i2 * f);
                layoutParams.height = (int) (i * f);
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    @Override // X.C0XZE
    public final void LIZ(int i, int i2, ImageView imageView) {
        if (imageView != null) {
            LIZ.getClass();
            LayoutParamExtensionsKt.setLayoutWidth(imageView, LJIIZILJ(i));
            LayoutParamExtensionsKt.LIZLLL(imageView, LJIIZILJ(i2));
        }
    }

    @Override // X.C0XZE
    public final int LIZIZ(int i, int i2, int i3) {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LJIIIZ(i, i2, i3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static int LJIIIZ(int i, int i2, int i3) {
        float fLJIJJ = LJIJJ();
        if (fLJIJJ != FontMode.StandardFont100.getFontScale()) {
            if (fLJIJJ == FontMode.LargeFont115.getFontScale()) {
                return i + i2;
            }
            if (fLJIJJ != FontMode.LargeFont130.getFontScale()) {
                return i;
            }
            return i + i3;
        }
        return i;
    }

    public static TouchDelegate LJIIJ(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
        int iWidth = (i - rect.width()) / 2;
        int iHeight = (i2 - rect.height()) / 2;
        if (iWidth < 0) {
            iWidth = 0;
        }
        if (iHeight < 0) {
            iHeight = 0;
        }
        rect.left -= iWidth;
        rect.top -= iHeight;
        rect.right += iWidth;
        rect.bottom += iHeight;
        return new TouchDelegate(rect, view);
    }

    @Override // X.C0XZE
    public final void LJI(int i, int i2, int i3, View view) {
        if (view != null) {
            int iLIZIZ = LIZ.LIZIZ(i, i2, i3);
            LayoutParamExtensionsKt.setLayoutWidth(view, iLIZIZ);
            LayoutParamExtensionsKt.LIZLLL(view, iLIZIZ);
        }
    }

    public static void LJJI(ProfileLargeFontModeUtil profileLargeFontModeUtil, TextView textView, CharSequence text, CharSequence simpleText) {
        float fontScale = FontMode.LargeFont115.getFontScale();
        profileLargeFontModeUtil.getClass();
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(simpleText, "simpleText");
        if (LJIJI() >= fontScale) {
            textView.setText(simpleText);
        } else {
            textView.setText(text);
        }
    }
}
