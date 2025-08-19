package com.ss.android.ugc.aweme.closefriends.util;

import X.InterfaceC1149720fup;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes35.dex */
public final class MomentLargeFontModeUtil implements InterfaceC1149720fup {
    public static final MomentLargeFontModeUtil LIZ = new MomentLargeFontModeUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(393));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(392));

    @Override // X.InterfaceC1149720fup
    public final int LIZ(int i) {
        if (((Boolean) LIZJ.getValue()).booleanValue()) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * FontMode.LargeFont115.getFontScale());
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
