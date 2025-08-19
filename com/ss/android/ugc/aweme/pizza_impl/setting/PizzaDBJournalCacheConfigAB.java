package com.ss.android.ugc.aweme.pizza_impl.setting;

import X.C1790250wZw;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@ABKey("pizza_db_journal_cache_config_ab")
/* loaded from: classes30.dex */
public final class PizzaDBJournalCacheConfigAB {

    @Group(isDefault = true, value = "不开启")
    public static final C1790250wZw LIZ = new C1790250wZw(false, false, 0, null, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(202));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS333S0000000_35.get$arr$(203));

    public static C1790250wZw LIZ() {
        return (C1790250wZw) LIZIZ.getValue();
    }
}
