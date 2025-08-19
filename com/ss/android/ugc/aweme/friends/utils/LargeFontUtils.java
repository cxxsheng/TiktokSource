package com.ss.android.ugc.aweme.friends.utils;

import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class LargeFontUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(340));

    public static float LIZ() {
        return LargeFontModeService.LIZ().getFontMode().getFontScale();
    }
}
