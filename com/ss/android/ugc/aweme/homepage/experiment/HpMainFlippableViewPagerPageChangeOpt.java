package com.ss.android.ugc.aweme.homepage.experiment;

import X.C037H;
import X.C037J;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("hp_main_flippable_viewpager_page_change_opt")
/* loaded from: classes12.dex */
public final class HpMainFlippableViewPagerPageChangeOpt {

    @Group(isDefault = true, value = "关闭")
    public static final C037H LIZ = new C037H(Boolean.FALSE, null, null, null, null);
    public static final Lazy LIZIZ;

    public static C037H LIZ() {
        return (C037H) LIZIZ.getValue();
    }

    static {
        Boolean bool = Boolean.TRUE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("default", new C037J(20L, 50L, bool));
        new C037H(bool, null, null, null, linkedHashMap);
        LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS297S0000000_1.get$arr$(555));
    }
}
