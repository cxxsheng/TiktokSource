package com.ss.android.ugc.aweme.qrcode.utils;

import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class QRLargeFontUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(618));

    public static float LIZIZ() {
        return LargeFontModeService.LIZ().getFontMode().getFontScale();
    }

    public static float LIZ() {
        float fontScale = FontMode.StandardFont100.getFontScale();
        float fontScale2 = FontMode.LargeFont130.getFontScale();
        float fLIZIZ = LIZIZ();
        if (fontScale <= fLIZIZ && fLIZIZ <= fontScale2) {
            return LIZIZ();
        }
        return 1.0f;
    }
}
