package com.ss.android.ugc.aweme.playlet.experiment;

import X.C781610Uea;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("playlet_app_widget_guide_style_v3_strategy_exp")
/* loaded from: classes13.dex */
public final class PlayletAppWidgetGuideStyleV3StrategyExp {

    @Group(isDefault = true, value = "默认配置")
    public static final C781610Uea LIZ = new C781610Uea(0, "rank", true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(816));

    public static boolean LIZ() {
        Lazy lazy = LIZIZ;
        if (((C781610Uea) lazy.getValue()).LIZIZ() == 1 || ((C781610Uea) lazy.getValue()).LIZIZ() == 2) {
            return true;
        }
        return false;
    }
}
