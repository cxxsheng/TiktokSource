package com.ss.android.ugc.aweme.commercialize.feed.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("loki_button_expand_click_area")
/* loaded from: classes17.dex */
public final class LokiRenderClickAreaExperiment {

    @Group(isDefault = true, value = "不扩大点击区域")
    public static final LokiButtonClickAreaConfig LIZ = new LokiButtonClickAreaConfig(false, new ArrayList(), true, 0, 0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(416));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(418));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(419));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(420));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(417));

    public static final LokiButtonClickAreaConfig LIZ() {
        return (LokiButtonClickAreaConfig) LIZIZ.getValue();
    }

    public static boolean LIZIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (LIZ().getForceNeedHitIds() && !LIZ().getSupportComponentIds().contains(type)) {
            return false;
        }
        return true;
    }
}
