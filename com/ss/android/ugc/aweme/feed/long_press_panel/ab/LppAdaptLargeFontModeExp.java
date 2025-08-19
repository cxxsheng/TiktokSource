package com.ss.android.ugc.aweme.feed.long_press_panel.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("lpp_big_font_adapt_mode")
/* loaded from: classes18.dex */
public final class LppAdaptLargeFontModeExp {
    public static final LppAdaptLargeFontModeExp LIZ = new LppAdaptLargeFontModeExp();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(403));

    public static boolean LIZLLL() {
        if (LIZIZ() == 1.3f) {
            return true;
        }
        return false;
    }

    public static int LJ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    public static boolean LIZ() {
        if (LJ() == 0 || LIZJ() <= 1.0f) {
            return false;
        }
        return true;
    }

    public static float LIZIZ() {
        if (LIZJ() > 1.15f) {
            return 1.3f;
        }
        if (LIZJ() > 1.0f) {
            return 1.15f;
        }
        return 1.0f;
    }

    public static float LIZJ() {
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            return fontMode.getFontScale();
        }
        return 1.0f;
    }
}
