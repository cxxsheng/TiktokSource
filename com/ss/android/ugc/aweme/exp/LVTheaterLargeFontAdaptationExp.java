package com.ss.android.ugc.aweme.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.playlet.PlayletInjectService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("theater_large_font_adaptation_exp")
/* loaded from: classes.dex */
public final class LVTheaterLargeFontAdaptationExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LVTheaterLargeFontAdaptationExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "theater_large_font_adaptation_exp", 31744, false));
        }
    });

    public static boolean LIZ() {
        if (PlayletInjectService.LIZJ().LIZ() && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
