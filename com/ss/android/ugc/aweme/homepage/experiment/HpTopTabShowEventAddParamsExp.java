package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Collections;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

@ABKey("hp_top_tab_show_add_params_support_scene")
/* loaded from: classes37.dex */
public final class HpTopTabShowEventAddParamsExp {

    @Group(isDefault = true, value = "线上对照")
    public static final List<String> LIZ;
    public static final Lazy LIZIZ;

    static {
        List<String> listSingletonList = Collections.singletonList("cold_launch");
        Intrinsics.checkNotNullExpressionValue(listSingletonList, "singletonList(...)");
        LIZ = listSingletonList;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(332));
    }
}
