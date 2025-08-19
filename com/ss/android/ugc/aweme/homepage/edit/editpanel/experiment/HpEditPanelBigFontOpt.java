package com.ss.android.ugc.aweme.homepage.edit.editpanel.experiment;

import X.C951430al0;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("hp_edit_panel_big_font_opt")
/* loaded from: classes16.dex */
public final class HpEditPanelBigFontOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(893));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static float LIZIZ() {
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            int i = C951430al0.LIZ[fontMode.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return 17.0f;
                }
                return 16.0f;
            }
            return 18.0f;
        }
        return 16.0f;
    }
}
